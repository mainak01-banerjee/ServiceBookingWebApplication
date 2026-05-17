package in.astrosatyaski.Web.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DeleteHoroscopeRequest {
    String username;
    String password;
    Long id;
}
