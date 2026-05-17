package in.astrosatyaski.Web.controllers;

import in.astrosatyaski.Web.Responses.AuthenticationResponse;
import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.Flag;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.module.Payment;
import in.astrosatyaski.Web.requests.*;
import in.astrosatyaski.Web.services.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.sql.Time;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.*;

@Controller
@AllArgsConstructor
public class DashboardController {

    private final HoroscopeService horoscopeService;
    public final ClientService clientSevice;
    public final PaymentService paymentService;
    private final GenerateReadingsService generateReadingsService;
    private static final Logger logger = LoggerFactory.getLogger(DashboardController.class);

    private final JwtService jwtService;
    private final AuthenticationService authService;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "ModernDashBoard";
    }



    @PostMapping("/dashboard/generate-readings")
    public ResponseEntity<String> populateReadings() throws IOException, InterruptedException {



                generateReadingsService.populateRedingOnappStart();

                return ResponseEntity.ok().body("{ \"message\":\"populated reading sucessfully\"}");
    }



//    @PostMapping("/dashboard/add-reading")
//    public ResponseEntity<String> addReading(@RequestBody HoroscopeRequest request) {
//        String username = request.getUsername();
//        String password = request.getPassword();
//        String url = authUrl;
//
//        // Create JSON request body for authentication
//        String body = String.format("{\"username\": \"%s\", \"password\": \"%s\"}", username, password);
//
//
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
//
//        RestTemplate restTemplate = new RestTemplate();
//
//        try {
//            // Authenticate the user
//            ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);
//
//            if (response.getStatusCode().is2xxSuccessful()) {
//                LocalDate today = LocalDate.now();
//                int year = today.getYear();
//                int month = today.getMonthValue();
//                Flag flag=request.getFlag();
//                LocalDate startDate = today;
//                LocalDate endDate = today;
//
//                switch (flag) {
//                    case daily:
//                        // today is both start and end
//                        startDate = today;
//                        endDate = today;
//                        break;
//
//                    case weekly:
//                        // Get Monday as start of the week and Sunday as end
//                        startDate = today.with(java.time.DayOfWeek.MONDAY);
//                        endDate = startDate.plusDays(6);
//                        break;
//
//                    case monthly:
//                        // 1st to last day of the month
//                        startDate = today.withDayOfMonth(1);
//                        endDate = today.withDayOfMonth(today.lengthOfMonth());
//                        break;
//
//                    case yearly:
//                        // Jan 1 to Dec 31 of the current year
//                        startDate = today.withDayOfYear(1);
//                        endDate = today.withMonth(12).withDayOfMonth(31);
//                        break;
//                }
//
//                if(horoscopeService.getHoroscopeBysignAndFlagAndDateAndRemovalDate(request.getSign(),request.getFlag(),startDate,endDate)!=null){
//                    return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("Reading Already Present!");
//                }
//                Horoscope horoscope = Horoscope.builder()
//                        .sign(request.getSign())
//                        .general(request.getGeneral())
//                        .love(request.getLove())
//                        .career(request.getCareer())
//                        .finance(request.getFinance())
//                        .date(startDate)
//                        .flag(flag)
//                        .year(year)
//                        .month(month)
//                        .removalDate(endDate)
//                        .build();
//                logger.info("Adding Reading:"+horoscope.toString());
//
//                horoscopeService.saveHoroscope(horoscope);
//
//                return ResponseEntity.ok().body("reading added sucessfully");
//            } else {
//                return ResponseEntity.status(response.getStatusCode()).body("Authentication failed: " + response.getStatusCode());
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error");
//        }
//    }
//
//    @PostMapping("/dashboard/delete-reading")
//    public ResponseEntity<String> deleteReading(@RequestBody HoroscopeRequest request) {
//
//        String username = request.getUsername();
//        String password = request.getPassword();
//        logger.warn("body"+username+password);
//
//        String url = authUrl;
//        String body = String.format("{\"username\": \"%s\", \"password\": \"%s\"}", username, password);
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
//        RestTemplate restTemplate = new RestTemplate();
//        try {
//            // Authenticate the user
//            ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);
//
//            if (response.getStatusCode().is2xxSuccessful()) {
//                Long id=request.getId();
//
//                horoscopeService.deleteHoroscopeById(id);
//
//                return ResponseEntity.ok().body("reading added sucessfully");
//            } else {
//                return ResponseEntity.status(response.getStatusCode()).body("Authentication failed: " + response.getStatusCode());
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error");
//        }
//    }
//
//    @PostMapping("/dashboard/add-client")
//    public ResponseEntity<String> addClient(@RequestBody ClientDTO request) {
//
//
//        String username = request.getUsername();
//        String password = request.getPassword();
//        String url = authUrl;
//
//        // Create JSON request body for authentication
//        String body = String.format("{\"username\": \"%s\", \"password\": \"%s\"}", username, password);
//
//
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
//
//        RestTemplate restTemplate = new RestTemplate();
//
//        try {
//            // Authenticate the user
//            ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);
//
//            if (response.getStatusCode().is2xxSuccessful()) {
//
//                StringBuilder responseMessage = new StringBuilder();
//                responseMessage.append("{"+"\n");
//                Client client = Client.builder().name(request.getName())
//                        .email(request.getEmail())
//                        .phone(request.getPhone())
//                        .birthday(request.getBirthday())
//                        .birthtime(request.getBirthtime())
//                        .message(request.getMessage())
//                        .build();
//                if(request.getPhone().startsWith("0")){
//                    String phone=request.getPhone().substring(1);
//                    client.setPhone(phone);
//                }
//
//                if(!clientSevice.clientExists(client.getName(), client.getPhone())){
//                    if(request.getBirthday()==null){
//                        responseMessage.append("Client: Birthdate required"+"\n"+"}");
//                        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMessage.toString());
//                    }
//                    clientSevice.save(client);
//                    responseMessage.append("Client: added successfully "+"\n");
//                }
//                else {
//                    client=clientSevice.getClientByNameAndPhone(client.getName(),client.getPhone());
//                    responseMessage.append("Client : exists "+"\n");
//                }
//
//
//
//                if (!request.getPayments().getFirst().getTransactionId().isEmpty()) {
//                    List<PaymentDTO> payments = request.getPayments();
//                    logger.info(""+payments);
//                    for (PaymentDTO payment : payments) {
//                        String transactionId=payment.getTransactionId();
//                        if(paymentService.transactionIdExists(transactionId)) {
//                            responseMessage.append("Payment : Already Exists: Cannot Accept Payment with TransactionId: ").append(transactionId).append("\n");
//                            return new ResponseEntity<>(responseMessage.append("success: conflict"+"\n"+"}").toString(), HttpStatus.CONFLICT);
//                        }
//                        else {
//                            Payment newPayment = Payment.builder()
//                                    .transactionId(transactionId)
//                                    .paymentDate(payment.getPaymentDate())
//                                    .paymentType(payment.getPaymentType())
//                                    .reasonOfPayment(payment.getReasonOfPayment())
//                                    .amount(payment.getAmount())
//                                    .client(client).build();
//                            paymentService.savePayment(newPayment);
//                            responseMessage.append("Payment : transactionId: ").append(transactionId).append(" ").append("Saved Successfully"+"\n");
//
//                        }
//                    }
//                }else {
//                    responseMessage.append("Payments: TransactionId: not in request"+"\n");
//                }
//
//                return ResponseEntity.ok().body(responseMessage.append("Success: ok"+"\n"+"}").toString());
//            } else {
//                return ResponseEntity.status(response.getStatusCode()).body("Authentication failed: " + response.getStatusCode());
//            }
//        } catch (Exception e) {
//            logger.warn("Internal server error: "+ e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error:"+e.getMessage());
//        }
//    }
//    @PostMapping("/dashboard/delete-client")
//    public ResponseEntity<String> deleteClient(@RequestBody ClientDTO request) {
//        String username = request.getUsername();
//        String password = request.getPassword();
//        logger.warn("body"+username+password);
//
//        String url = authUrl;
//        String body = String.format("{\"username\": \"%s\", \"password\": \"%s\"}", username, password);
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
//        RestTemplate restTemplate = new RestTemplate();
//        try {
//            // Authenticate the user
//            ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);
//
//            if (response.getStatusCode() == HttpStatusCode.valueOf(200)) {
//                long id=request.getId();
//
//               logger.info("deleting client with id: "+id);
//               clientSevice.deleteClient(id);
//
//                return ResponseEntity.ok().body("client deleted sucessfully");
//            } else {
//                return ResponseEntity.status(response.getStatusCode()).body("Authentication failed: " + response.getStatusCode());
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error: "+e.getMessage());
//        }
//
//    }
//
//    @PostMapping("/dashboard/delete-payment")
//    public ResponseEntity<String> deletePayment(@RequestBody PaymentDTO request) {
//        String username = request.getUsername();
//        String password = request.getPassword();
//        logger.warn("body: username = " + username + ", password = " + password);
//
//
//
//        String url = authUrl;
//        String body = String.format("{\"username\": \"%s\", \"password\": \"%s\"}", username, password);
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
//
//        RestTemplate restTemplate = new RestTemplate();
//
//        try {
//            // Authenticate the user
//            ResponseEntity<String> response = restTemplate.postForEntity(url, requestEntity, String.class);
//
//            if (response.getStatusCode() == HttpStatus.OK) {// Use HttpStatus.OK for checking 200
//
//                logger.warn(""+request);
//                Long pId =  request.getId();
//
//                if (pId == 0) {
//                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("TransactionId: not in request");
//                }
//
//                // Check if the payment exists
//                if (paymentService.paymentExists(pId)) {
//                    paymentService.deletePayment(pId);
//                    return ResponseEntity.ok().body("Payment deleted successfully");
//                } else {
//                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("TransactionId: not Found");
//                }
//            } else {
//                return ResponseEntity.status(response.getStatusCode()).body("Authentication failed: " + response.getStatusCode());
//            }
//        } catch (Exception e) {
//            logger.error("Error during payment deletion: ", e);  // Log the exception message
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal server error: " + e.getMessage());
//        }
//    }




    @GetMapping("/login")
    public String login() {
        return "login";
    }

}
