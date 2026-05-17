package in.astrosatyaski.Web.requests;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class KundaliRequest {
    String name;
    String phone;
    String email;
    LocalDate date;
    LocalTime time;
    Long latitude;
    Long longitude;
}
