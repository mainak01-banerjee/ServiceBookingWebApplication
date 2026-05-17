package in.astrosatyaski.Web.requests;

import in.astrosatyaski.Web.module.Flag;
import in.astrosatyaski.Web.module.Sign;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HoroscopeRequest {

    private Long id;

    private String username;

    private String password;

    private Sign sign;

    private String general;

    private String love;

    private String career;

    private String finance;

    private Flag flag;



}
