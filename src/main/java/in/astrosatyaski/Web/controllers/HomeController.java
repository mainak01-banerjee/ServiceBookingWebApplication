package in.astrosatyaski.Web.controllers;

import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.module.Order;
import in.astrosatyaski.Web.module.Sign;
import in.astrosatyaski.Web.requests.ContactRequest;
import in.astrosatyaski.Web.requests.KundaliRequest;
import in.astrosatyaski.Web.services.*;
import jakarta.xml.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@Controller
@AllArgsConstructor
public class HomeController {

    private final MessageService messageService;
    private final HoroscopeService horoscopeService;
    private final Logger logger = LoggerFactory.getLogger(HomeController.class);
    private  final KundaliService kundaliService;
    private  final ClientService clientService;
    private final OrderService orderService;
    private final JwtService jwtService;
    private final AstroServiceService astroServiceService;
    private final String baseUrl = "https://astrosatyaki.in";



    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("date", LocalDate.now());
        return "home";
    }

    @GetMapping("/service")
    public String service(Model model) {
        model.addAttribute("date", LocalDate.now());
        //model.addAttribute("astroService",astroServiceService.findAll());
       // logger.info(astroServiceService.findAll().toString());
        return "services";
    }

    @PostMapping("/contact")
    public ResponseEntity<String> contact(@RequestBody ContactRequest request) throws URISyntaxException {
         final String my_chat_id = "2026118946";
         final String client_chat_id="5376064066";
        StringBuilder message = new StringBuilder();
        LocalDate today = LocalDate.now();
        message.append("name: ").append(request.getName()).append("\n");
        message.append("email: ").append(request.getEmail()).append("\n");
        message.append("phone: ").append(request.getPhone()).append("\n");
        message.append("date: ").append(today).append("\n");
        try {
            messageService.sendMessage(message.toString(),client_chat_id);
            return ResponseEntity.ok().build();
        }catch (Exception e){
            logger.error(e.getMessage());
            try{
                messageService.sendMessage(message +"error"+e.getMessage(),my_chat_id);

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }catch (Exception e1){
                logger.error(e1.getMessage());
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
        }
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("date", LocalDate.now());
        return "about";
    }

    @GetMapping(value = "/sitemap.xml", produces = MediaType.APPLICATION_XML_VALUE)
    @ResponseBody
    public Sitemap generateSitemap() {
        List<Horoscope> readings = horoscopeService.getAllHoroscope();
        List<Url> urls = new ArrayList<>();

        urls.add(new Url(baseUrl + "/", LocalDate.now().toString(), "monthly", "1.0"));
        urls.add(new Url(baseUrl + "/service", LocalDate.now().toString(), "monthly", "1.0"));
        urls.add(new Url(baseUrl + "/about", LocalDate.now().toString(), "yearly", "1.0"));
        urls.add(new Url(baseUrl + "/horoscope", LocalDate.now().toString(), "daily", "1.0"));
        urls.add(new Url(baseUrl + "/kundali", LocalDate.now().toString(), "yearly", "1.0"));
        urls.add(new Url(baseUrl+"/terms-and-conditions", LocalDate.now().toString(), "yearly", "1.0"));
        urls.add(new Url(baseUrl+"/privacy-policy", LocalDate.now().toString(), "yearly", "1.0"));
        urls.add(new Url(baseUrl+"/refund-policy", LocalDate.now().toString(), "yearly", "1.0"));
        urls.add(new Url(baseUrl+"/contact-us", LocalDate.now().toString(), "yearly", "1.0"));
        urls.add(new Url(baseUrl+"/shipping-policy", LocalDate.now().toString(), "yearly", "1.0"));
        Sign[] signs = Sign.values();
        for (Sign sign : signs) {
            urls.add(new Url(baseUrl+"/horoscope/r/"+sign.toString(),LocalDate.now().toString(),"daily", "1.0"));
        }

        for (Horoscope reading : readings) {
            Sign sign = reading.getSign();
            urls.add(new Url(baseUrl + "/horoscope/readings/" + sign.toString() + "/"+reading.getFlag().name()+"/from/"+reading.getDate()+"/to/"+reading.getRemovalDate(), reading.getDate().toString(), reading.getFlag().toString(), "1.0"));
        }

        return new Sitemap(urls);
    }


    @Setter
    @XmlRootElement(name = "urlset", namespace = "http://www.sitemaps.org/schemas/sitemap/0.9")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Sitemap {
        @XmlElement(name = "url", namespace = "http://www.sitemaps.org/schemas/sitemap/0.9")
        private List<Url> url;

        public Sitemap() {}

        public Sitemap(List<Url> url) {
            this.url = url;
        }
    }

    @Setter
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Url {
        @XmlElement(namespace = "http://www.sitemaps.org/schemas/sitemap/0.9")
        private String loc;
        @XmlElement(namespace = "http://www.sitemaps.org/schemas/sitemap/0.9")
        private String lastmod;
        @XmlElement(namespace = "http://www.sitemaps.org/schemas/sitemap/0.9")
        private String changefreq;
        @XmlElement(namespace = "http://www.sitemaps.org/schemas/sitemap/0.9")
        private String priority;

        public Url() {}

        public Url(String loc, String lastmod, String changefreq, String priority) {
            this.loc = loc;
            this.lastmod = lastmod;
            this.changefreq = changefreq;
            this.priority = priority;
        }
    }


//    @CrossOrigin(origins = "https://astrosatyaki.in", allowedHeaders = "*")
    @PostMapping("/getkundali")
    public ResponseEntity<String> getkundali(@RequestBody KundaliRequest request)  {
        String user = request.getName();
        String email = request.getEmail();
        String phone = request.getPhone();
        logger.info("User: " + user + " Email: " + email + " Phone: " + phone);

        LocalDate birthday = request.getDate();
        LocalTime time = request.getTime();
        double latitude = request.getLatitude();
        double longitude = request.getLongitude();

        if (email == null || user == null || phone == null || birthday == null || time == null || latitude == 0 || longitude == 0) {
            return ResponseEntity.badRequest().body("Bad Request");
        }
        Client client = Client.builder().name(request.getName()).email(email).phone(phone)
                .birthday(request.getDate()).birthtime(request.getTime()).message("Client Made BirthChart Using Website on date: "+LocalDate.now().toString()).build();

        if(!clientService.clientExists(client.getName(),client.getPhone())){
            clientService.save(client);
        }

        logger.info(client.getName()+"visited Website on date to see birthChart: "+LocalDate.now().toString());

        String kundali = kundaliService.getKundali(birthday, time, latitude, longitude);

        logger.info("response: "+kundali);

        return ResponseEntity.ok().body(kundali);
    }

    @GetMapping("/kundali")
    public String KundaliPage(){
        return "Kundali";
    }


    @GetMapping("/success")
    public String successPage(@RequestParam("orderId") String orderId,@RequestParam("key") String key,Model model) {
        Order order=orderService.findById(orderId);

        if(order!=null&&order.getSecretKey().equals(key) && jwtService.verifyAndValidateToken(key)) {
            model.addAttribute("orderId", orderId);
            model.addAttribute("key",key);
            model.addAttribute("order",order);
            model.addAttribute("uri","https://astrosatyaki.in/success?orderId="+orderId+"&key="+key);
            return "success";
        }
          RedirectView redirectView = new RedirectView("/home" );
        return redirectView.getUrl();
    }

    @GetMapping("/failure")
    public String faliurePage(@RequestParam("orderId") String orderId,@RequestParam("key") String key,Model model) {
        Order order=orderService.findById(orderId);
        if(order!=null&&order.getSecretKey().equals(key) && jwtService.verifyAndValidateToken(key)) {
            model.addAttribute("orderId", orderId);
            model.addAttribute("key",key);
            model.addAttribute("order",order);
            //delete order
            return "failure";
        }
        return "home";
    }



}
