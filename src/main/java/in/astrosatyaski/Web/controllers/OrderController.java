package in.astrosatyaski.Web.controllers;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.events.PdfDocumentEvent;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import in.astrosatyaski.Web.Misc.FooterHandler;
import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.OrderStatus;
import in.astrosatyaski.Web.requests.ChangeOrderStatusRequest;
import in.astrosatyaski.Web.requests.DeleteOrderRequest;
import in.astrosatyaski.Web.requests.GetOrdersRequest;
import in.astrosatyaski.Web.requests.OrderRequest;
import in.astrosatyaski.Web.services.ClientService;
import in.astrosatyaski.Web.services.JwtService;
import in.astrosatyaski.Web.services.OrderService;
import io.jsonwebtoken.Claims;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;
    private final ClientService clientService;
    private final JwtService jwtService;
    private final Logger logger = LoggerFactory.getLogger(OrderController.class);


    @Value("${razorpay.auth.KEY_ID}")
    private  String KEY_ID ;

    @Value("${razorpay.auth.KEY_SECRET}")
    private  String KEY_SECRET ;
    private static final double[] servicePrice={309,318,507,507,651,705,1200,2100,3505};
    private static final String[] serviceName={"Online Consultation","Tarot Reading","Palm Reading","Numerology Consultation","Offline Consultation","Marriage Matching","Janam Patrika","Vastu Visit","Special Premium Kusthi"};

    @PostMapping("/create")
    public String createOrder(@RequestBody OrderRequest orderReq) throws RazorpayException {
        RazorpayClient razorpay = new RazorpayClient(KEY_ID, KEY_SECRET);
        JSONObject orderRequest = new JSONObject();
        long serviceId=orderReq.getServiceId();
        String name=orderReq.getName();
        String phone=orderReq.getPhone();
        String email=orderReq.getEmail();
        LocalDate birthday=orderReq.getBirthday();
        System.out.println("name"+name+"phone"+phone+"email"+email+"birthday"+birthday+"serviceId"+serviceId);
        if(phone.trim().length()!=10){
            return "{\"error\":\"Order Cannot be created\"}";
        }

        String orderSecret=phone.trim().substring(phone.length()-4);
        orderSecret=orderSecret+birthday.getMonth().name()+birthday.getDayOfMonth();


        //System.out.println("serviceId: " + serviceId + " ,Length: " + (servicePrice.length - 3));

        if(serviceId<servicePrice.length && serviceId>=0){
            double amount=servicePrice[(int) serviceId];
            orderRequest.put("amount", amount * 100);
            orderRequest.put("currency", "INR");
            JSONArray notes = new JSONArray();
            notes.put(serviceName[(int) serviceId]);
            orderRequest.put("notes", notes);
            Order order = razorpay.orders.create(orderRequest);

            //create order in this app

            Client client = clientService.findOrCreate(
                    name,
                    birthday,
                    phone,
                    email
            );


            orderSecret=jwtService.generateToken(orderSecret,order.get("id"), (int) serviceId,serviceName[(int) serviceId],client.getId());

            in.astrosatyaski.Web.module.Order appOrder = in.astrosatyaski.Web.module.Order.builder()
                    .orderId(order.get("id"))
                    .amount(((Number) order.get("amount")).doubleValue()/100)
                    .services(serviceName[(int) serviceId])
                    .paymentStatus(order.get("status"))
                    .client(client)
                    .clientName(name)
                    .clientPhone(phone)
                    .clientEmail(email)
                    .clientBirthDay(birthday)
                    .dateCreated(new Date())
                    .orderStatus(OrderStatus.CREATED)
                    .secretKey(orderSecret)
                    .build();



            orderService.save(appOrder);


            return order.toString();

        }
        return "{\"error\":\"Order Cannot be created\"}";
    }


    @Transactional
    @PostMapping("/payment-callback")
    public RedirectView paymentCallback(
            @RequestParam("razorpay_order_id") String razorpayOrderId,
            @RequestParam("razorpay_payment_id") String razorpayPaymentId,
            @RequestParam("razorpay_signature") String razorpaySignature) throws RazorpayException {
        try {
            // Verify the payment signature here
            in.astrosatyaski.Web.module.Order order = orderService.findById(razorpayOrderId);
            String signature = order.getOrderId() + "|" + razorpayPaymentId;
            boolean isValid = Utils.verifySignature(signature, razorpaySignature, KEY_SECRET);

            String key=order.getSecretKey();
            if (isValid) {
                // Payment successful
                //System.out.println("Success");
                //paid we verify by  razorpay utils medthod

                // we update the paid status in out database

                order.setPaymentStatus("paid");
                order.setOrderStatus(OrderStatus.ACCEPTED);

                //orderService.save(order);
                //redirect (will need to make sure of security here)
                return new RedirectView("/success?orderId=" + razorpayOrderId+"&key="+key);
            } else {
                // Payment failed
                System.out.println("failed");

                order.setPaymentStatus("failed");
                order.setOrderStatus(OrderStatus.REJECTED);

                //orderService.save(order);
                return new RedirectView("/failure?orderId="+razorpayOrderId+"&key="+key);
            }
        } catch (RazorpayException e) {
            System.err.println("Razorpay Exception during callback: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("General Exception during callback: " + e.getMessage());
            throw new RazorpayException("General exception during callback");
        }
    }




    @GetMapping("/receipt")
    public ResponseEntity<?> generateReceipt(@RequestParam("orderId") String orderId,@RequestParam("key") String key)  {

        if (orderId == null || orderId.isEmpty() || key == null || key.isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }
        in.astrosatyaski.Web.module.Order order = orderService.findById(orderId);
        if(order==null){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }
        String orderSecret = order.getSecretKey();
        if(!orderSecret.equals(key)){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }
        if(!jwtService.verifyAndValidateToken(key)){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }

        Claims claims=jwtService.extractClaims(key);

        String orderid=(String) claims.get("id");
        String serviceId = (String) claims.get("sid");
        String service=(String) claims.get("ser");
        String secret=(String) claims.get("sec");
        String clientId=(String) claims.get("cid");

       // System.out.println("orderId: "+orderid+"service: "+service+"serviceId: "+serviceId+"secret: "+secret+"clientId: "+clientId);


        if(!orderid.equals(orderId)){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }

        Client client = clientService.findClientById(Long.parseLong(clientId));


        if(client==null){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }

        String phone= client.getPhone();
        LocalDate birthday = client.getBirthday();

        String calculatedSecret=phone.substring(phone.length()-4);
        calculatedSecret=calculatedSecret+birthday.getMonth().name()+birthday.getDayOfMonth();
        if(!calculatedSecret.equals(secret)){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }

        int intServId=Integer.parseInt(serviceId);
        if(!(intServId<serviceName.length && intServId>=0)){
            return ResponseEntity
                    .badRequest()
                    .body(new byte[0]);
        }


        try {
            // Output stream to hold the PDF in memory
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            // Initialize PDF writer
            PdfWriter writer = new PdfWriter(baos);

            // Initialize PDF document
            PdfDocument pdf = new PdfDocument(writer);

            String supportNumber = "+91-9547882055";
            String uri= "https://astrosatyaki.in/order/receipt?orderId="+orderId+"&key="+key;
            pdf.addEventHandler(PdfDocumentEvent.END_PAGE, new FooterHandler(secret, supportNumber));

            // Initialize document
            Document document = new Document(pdf);

            // logo
            //String logoPath = "src/main/resources/static/css/images/logo.png";
            ImageData imageData = ImageDataFactory.create("https://astrosatyaki.in/css/images/logo.png");
            Image logo = new Image(imageData);
            logo.scaleToFit(200, 200);
            document.add(logo);





            // Customer Info
            document.add(new Paragraph("Name: "+order.getClient().getName()));
            document.add(new Paragraph("BirthDate: "+client.getBirthday()));
            document.add(new Paragraph("Phone: "+phone+" email: "+client.getEmail()));

            Date paidOn = order.getDateCreated();
            SimpleDateFormat formatter = new SimpleDateFormat("dd MMM yyyy");
            String dateOnly = formatter.format(paidOn);

            document.add(new Paragraph("Date: "+dateOnly+"\n\n"));
            document.add(new Paragraph("Order ID: "+order.getOrderId()));

            // Table
            float[] columnWidths = {200F, 50F, 150F};
            Table table = new Table(columnWidths);

            table.addCell("Service");
            table.addCell("Service Id");
            table.addCell("Price");

            double price=servicePrice[intServId];

            table.addCell(service);
            table.addCell(serviceId);
            table.addCell("Rs."+String.valueOf(price)+"/- only");


            document.add(table);

            // Total
            document.add(new Paragraph("\nRs."+price+"/- Only").setBold().setFontSize(14));
            document.add(new Paragraph("Payment Status: "+order.getPaymentStatus().toUpperCase()));
            document.add(new Paragraph("Order Status: "+order.getOrderStatus().toString().toUpperCase()));

            document.add(new Paragraph("\n"));

            document.add(new Paragraph("How This Works.").setBold().setFontSize(15).setUnderline());

            document.add(new Paragraph("* Send this Receipt in the Whatsapp  @ +91 9563192373"));
            document.add(new Paragraph("* Or We will reach out to you (please do practice patience)"));
            document.add(new Paragraph("To download bill again please visit: "+uri).setUnderline());



            document.close();

            // Build response
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=receipt.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(baos.toByteArray());

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }


    @PostMapping("/get-all-orders")
    public ResponseEntity<?> getOrders() {


                List<in.astrosatyaski.Web.module.Order> orders = orderService.findAll();

                return ResponseEntity.ok(orders);

    }

    @PostMapping("/delete-order")
    public ResponseEntity<?> deleteOrders(@RequestBody DeleteOrderRequest request){


                String orderId = request.getOrderId();
                if(orderId.isBlank()){
                   return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{ \"message\": \"Invalid Request\" }");
                }

               in.astrosatyaski.Web.module.Order order = orderService.findById(orderId);

               if(order==null){
                   return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{ \"message\": \"Order not found\" }");
               }

               orderService.delete(order);


                return ResponseEntity.ok("{ \"message\": \"Order Deleted Successfully\"}");



    }


    @PostMapping("/change-order-status")
    public ResponseEntity<?> changeOrderStatus(@RequestBody ChangeOrderStatusRequest request) {



                String orderId = request.getOrderId();
                if (orderId.isBlank()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{ \"message\": \"Invalid Request\" }");
                }

                in.astrosatyaski.Web.module.Order order = orderService.findById(orderId);

                if (order == null) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("{ \"message\": \"Order not found\" }");
                }

                OrderStatus orderStatus = request.getChangeOrderStatusTo();

                if (orderStatus == null) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("{ \"message\": \"Invalid Request\" }");
                }
                if(orderStatus==OrderStatus.REJECTED){
                    order.setPaymentStatus("toberefunded");
                }
                if(orderStatus==OrderStatus.REFUNDED){
                    order.setPaymentStatus("refunded");
                }
                order.setOrderStatus(orderStatus);
                orderService.save(order);

                return ResponseEntity.ok("{ \"message\": \"Order " +orderStatus+"\"}");

    }


}
