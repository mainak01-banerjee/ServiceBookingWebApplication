package in.astrosatyaski.Web.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderRequest {
    private String name;
    private String email;
    private String phone;
    private LocalDate birthday;
    private long serviceId;
}
