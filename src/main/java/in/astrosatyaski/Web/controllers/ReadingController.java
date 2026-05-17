package in.astrosatyaski.Web.controllers;


import in.astrosatyaski.Web.module.Client;
import in.astrosatyaski.Web.module.Horoscope;
import in.astrosatyaski.Web.requests.DeleteHoroscopeRequest;
import in.astrosatyaski.Web.requests.GetHoroscopeRequest;
import in.astrosatyaski.Web.services.HoroscopeService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;

@RestController
@RequiredArgsConstructor
public class ReadingController {
    private final HoroscopeService horoscopeService;


    @PostMapping("/get-all-readings")
    public ResponseEntity<?> getAllReadings() {

                return ResponseEntity.ok(horoscopeService.getAllHoroscope());


    }

    @PostMapping("/delete-reading")
    public ResponseEntity<?> deleteReading(@RequestBody DeleteHoroscopeRequest request){

                Long id= request.getId();
                if(id==null){
                    return ResponseEntity.badRequest().body("{ \"message\": \"Invalid Request\"}");
                }
                Horoscope horoscope = horoscopeService.getHoroscopeById(id);
                if(horoscope==null){
                    return ResponseEntity.badRequest().body("{ \"message\": \"Invalid Request\"}");
                }

                horoscopeService.deleteHoroscopeById(id);

                return ResponseEntity.ok("{ \"message\": \"Horoscope deleted successfully\"}");

    }
}
