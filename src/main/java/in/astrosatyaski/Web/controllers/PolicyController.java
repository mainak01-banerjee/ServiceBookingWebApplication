package in.astrosatyaski.Web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PolicyController {

    @GetMapping("/terms-and-conditions")
    public String termsPage() {
        return "terms"; // loads terms.html
    }

    @GetMapping("/privacy-policy")
    public String privacyPage() {
        return "privacy";
    }

    @GetMapping("/shipping-policy")
    public String disclaimerPage() {return "shipping";}

    @GetMapping("/contact-us")
    public String contactUsPage() {return "contactus";}

    @GetMapping("/refund-policy")
    public String refundPage() {
        return "refund";
    }
}
