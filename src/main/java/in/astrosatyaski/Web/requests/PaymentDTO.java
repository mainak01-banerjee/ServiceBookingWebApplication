package in.astrosatyaski.Web.requests;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PaymentDTO {
    private String username;
    private String password;
    private long id;
    private String transactionId;
    private String paymentType;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String reasonOfPayment;
}
