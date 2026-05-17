package in.astrosatyaski.Web.requests;

import in.astrosatyaski.Web.module.Payment;
import in.astrosatyaski.Web.requests.PaymentDTO;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class ClientDTO {
    private long id;
    private String username;
    private String password;
    private String name;
    private String phone;
    private String email;
    private LocalDate birthday;
    private LocalTime birthtime;
    private String message;
    private List<PaymentDTO> payments;
}

