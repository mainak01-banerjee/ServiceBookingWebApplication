package in.astrosatyaski.Web.repository;

import in.astrosatyaski.Web.module.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    public boolean existsPaymentByTransactionId(String transactionId);




}
