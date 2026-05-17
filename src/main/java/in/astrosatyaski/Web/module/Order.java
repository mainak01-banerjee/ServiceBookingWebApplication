package in.astrosatyaski.Web.module;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "orders")

public class Order{

    @Id
    String orderId;

    @ManyToOne
    @JoinColumn(name = "clientId" ,nullable = true)
    @JsonBackReference
    Client client;

    @Column(nullable = false)
    String services;

    @Column(nullable = false)
    Double amount;


    String clientName;

    String clientPhone;

    String clientEmail;

    LocalDate clientBirthDay;


    @Column(nullable = false,length = 1000)
    String secretKey;


    Date dateCreated;

    @Column(nullable = false,name = "status")
    String paymentStatus;


    OrderStatus orderStatus;

}
