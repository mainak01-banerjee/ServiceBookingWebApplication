package in.astrosatyaski.Web.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReadingPOJO {
    private String general;
    private String career;
    private String love;
    private String finance;
}
