package in.astrosatyaski.Web.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DeleteAstroServiceRequest {
    String username;
    String password;
    long serviceId;

}