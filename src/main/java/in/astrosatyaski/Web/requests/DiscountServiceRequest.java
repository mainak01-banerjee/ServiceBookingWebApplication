package in.astrosatyaski.Web.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DiscountServiceRequest {
    String username;
    String password;
    double discountPercentage;
    Long serviceId;
    Boolean setAll;
    Boolean setSome;
    List<Long> serviceIds;
}
