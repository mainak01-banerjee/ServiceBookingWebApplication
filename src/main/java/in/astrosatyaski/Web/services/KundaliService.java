package in.astrosatyaski.Web.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class KundaliService {

    private final RestTemplate restTemplate;
    private final Logger logger = LoggerFactory.getLogger(KundaliService.class);

    @Value("${master.username}")
    private String username;

    @Value("${master.password}")
    private String password;

    @Value("${kundali.url}")
    private String url;

    public String getKundali(LocalDate birthday, LocalTime time, double latitude, double longitude) {


        // Construct JSON body as string
        String body = "{"
                + "\"username\":\"" + username + "\","
                + "\"password\":\"" + password + "\","
                + "\"date\":\"" + birthday + "\","
                + "\"time\":\"" + time + "\","
                + "\"latitude\":\"" + latitude + "\","
                + "\"longitude\":\"" + longitude + "\""
                + "}";

        // Set headers if necessary (e.g., for content-type, authorization)
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        // Wrap body and headers into an HttpEntity
        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        // Make a POST request to the external service and get the response
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        if(response.getStatusCode()== HttpStatus.OK){
            return response.getBody();
        }

        return response.getBody();
    }



}
