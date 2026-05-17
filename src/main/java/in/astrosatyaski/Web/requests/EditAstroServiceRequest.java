package in.astrosatyaski.Web.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EditAstroServiceRequest {
    String username;
    String password;
    String serviceName;
    String serviceDescription;
    double price;
    String icon;
    long serviceId;
}
