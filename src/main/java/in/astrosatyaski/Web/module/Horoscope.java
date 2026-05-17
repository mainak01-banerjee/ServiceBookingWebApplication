package in.astrosatyaski.Web.module;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Getter
@Setter
public class Horoscope {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private Sign sign;

    @Column(columnDefinition = "Text", nullable = false)
    private String general;

    @Column(columnDefinition = "Text", nullable = false)
    private String career;

    @Column(columnDefinition = "Text", nullable = false)
    private String love;

    @Column(columnDefinition = "Text", nullable = false)
    private String finance;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private int month;

    @Column(nullable = false)
    private int year;

    @Column(nullable = false)
    private Flag flag;

    @Column(nullable = false)
    private LocalDate removalDate;



}
