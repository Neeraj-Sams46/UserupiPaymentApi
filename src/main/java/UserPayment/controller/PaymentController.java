package UserPayment.controller;
import UserPayment.Entity.Payment;
import UserPayment.PaymentService.PaymentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Value("${upi.id:7980114950@axl}")
    private String upiId;

    @Value("${upi.name:NEERAJ KUMAR}")
    private String upiName;	
    
    
    @PostMapping("/create")
    public Map<String, Object> createPayment(@RequestBody Payment payment) {
        Map<String, Object> response = new HashMap<>();

        try {
            if (payment.getPaymentMethod() == null || payment.getPaymentMethod().isEmpty()) {
                response.put("error", "Payment method is required.");
                return response;
            }

            
            String status = "PENDING";
            if ("UPI".equalsIgnoreCase(payment.getPaymentMethod())) {
                status = "SUCCESS";
            }
            payment.setStatus(status);

            Payment saved = paymentService.createPayment(payment);

            response.put("transactionId", saved.getTransactionId());
            response.put("status", saved.getStatus());

            if ("UPI".equalsIgnoreCase(saved.getPaymentMethod())) {
                double amount = saved.getAmount();

                String upiUrl = "upi://pay?pa=" + upiId +
                        "&pn=" + URLEncoder.encode(upiName, StandardCharsets.UTF_8) +
                        "&am=" + amount +
                        "&tn=Payment+for+" + saved.getTransactionId() +
                        "&cu=INR";

                String qrCodeUrl = "https://api.qrserver.com/v1/create-qr-code/?size=150x150&data=" +
                        URLEncoder.encode(upiUrl, StandardCharsets.UTF_8);

                response.put("qrCodeUrl", qrCodeUrl);
            }
            
        } catch (Exception e) {
            response.put("error", "Error occurred while processing payment: " + e.getMessage());
        }

        return response;
    }

    @GetMapping("/status/{transactionId}")
    public Map<String, Object> getPaymentStatus(@PathVariable String transactionId) {
        Map<String, Object> response = new HashMap<>();

        try {
            Optional<Payment> paymentOpt = paymentService.getPaymentStatus(transactionId);

            if (paymentOpt.isPresent()) {
                response.put("status", paymentOpt.get().getStatus());
            } else {
                response.put("status", "NOT_FOUND");
            }
        } catch (Exception e) {
            response.put("error", "Error occurred while fetching payment status: " + e.getMessage());
        }

        return response;
    }

    @GetMapping("/all")
    public List<Payment> getAllPayments() {
        try {
            return paymentService.getAllPayments();
        } catch (Exception e) {
            return List.of();
        }
    }

    @PutMapping("/update/status/{transactionId}")
    public Map<String, Object> updatePaymentStatus(@PathVariable String transactionId, @RequestParam String status) {
        Map<String, Object> response = new HashMap<>();

        try {
            Optional<Payment> paymentOpt = paymentService.getPaymentStatus(transactionId);

            if (paymentOpt.isPresent()) {
                Payment payment = paymentOpt.get();
                payment.setStatus(status);
                paymentService.updatePayment(payment);

                response.put("transactionId", payment.getTransactionId());
                response.put("status", payment.getStatus());
            } else {
                response.put("error", "Payment not found for transaction ID: " + transactionId);
            }
        } catch (Exception e) {
            response.put("error", "Error occurred while updating payment status: " + e.getMessage());
        }

        return response;
    }

    @DeleteMapping("/delete/id/{id}")
    public Map<String, Object> deletePaymentById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
        	
       
            Optional<Payment> paymentOpt = paymentService.getPaymentById(id);

            if (paymentOpt.isPresent()) {
            	
                paymentService.deletePaymentById(id);
                response.put("message", "Payment with ID " + id + " has been deleted.");
            } else {
                response.put("error", "Payment not found with ID: " + id);
            }
            
            
        } catch (Exception e) {
            response.put("error", "Error occurred while deleting payment: " + e.getMessage());
        }

        return response;
    }

}
