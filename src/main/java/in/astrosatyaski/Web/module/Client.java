package in.astrosatyaski.Web.module;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    private String email;

    @Column(nullable = false)
    private LocalDate birthday;


    private LocalTime birthtime;

    @OneToMany(mappedBy = "client",cascade = CascadeType.ALL,orphanRemoval=true)
    @Column(nullable = true)
    private List<Payment> payments = new ArrayList<>();

    @OneToMany(mappedBy = "client")
    @JsonManagedReference
    private List<Order> orders = new ArrayList<>();


    private String message;



}
