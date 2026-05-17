package in.astrosatyaski.Web.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterCredentialsRequest {

    private String masterUsername;
    private String masterPassword;
    private String username;
    private String password;
}
