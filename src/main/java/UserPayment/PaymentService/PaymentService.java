package UserPayment.PaymentService;

import UserPayment.Entity.Payment;
import UserPayment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment createPayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public Optional<Payment> getPaymentStatus(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment updatePayment(Payment payment) {
        return paymentRepository.save(payment);
    }


    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }


    public void deletePaymentById(Long id) {
        paymentRepository.deleteById(id);
    }

   
    public void deletePaymentByTransactionId(String transactionId) {
        paymentRepository.deleteByTransactionId(transactionId);
    }
}
