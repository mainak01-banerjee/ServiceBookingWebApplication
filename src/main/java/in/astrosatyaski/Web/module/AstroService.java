package in.astrosatyaski.Web.module;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class AstroService {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long serviceId;

    @Column(nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private String serviceDescription;

    @Column(nullable = false)
    private double price;

    private long opted;

    @Column(nullable = false)
    private String icon;
}
