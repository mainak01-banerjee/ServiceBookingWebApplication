package in.astrosatyaski.Web.requests;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddAstroServiceRequest {
    String username;
    String password;
    String serviceName;
    String serviceDescription;
    double price;
    String icon;
}
