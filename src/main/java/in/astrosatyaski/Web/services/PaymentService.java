package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.module.Payment;
import in.astrosatyaski.Web.repository.PaymentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;

   public boolean transactionIdExists(String transactionId) {
       return paymentRepository.existsPaymentByTransactionId(transactionId);
   }

   public boolean paymentExists(Long pId) {
       return paymentRepository.existsById(pId);
   }

   public void savePayment(Payment payment) {
       paymentRepository.save(payment);
   }

    public void deletePayment(Long pId) {
        // Ensure the payment exists before attempting to delete
        if (paymentRepository.existsById(pId)) {
            paymentRepository.deleteById(pId);
        } else {
            throw new RuntimeException("Payment with ID " + pId + " not found.");
        }
    }

}
