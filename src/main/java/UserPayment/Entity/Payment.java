package UserPayment.Entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;
    private String orderId;
    private double amount;
    private String paymentMethod;
    private String bankName;  
    private String name;
    private String email;
    private String status;
    private LocalDateTime createdAt;

    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;

    @PrePersist
    public void prePersist() {
        this.generateTransactionId();
        this.generateOrderId();
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public void generateTransactionId() {
        long timestamp = System.currentTimeMillis();
        int random = (int)(Math.random() * 1000);
        this.transactionId = "TXN" + timestamp + random;
    }

    private static long orderCounter = 1; 
    public void generateOrderId() {
        this.orderId = "ORD" + orderCounter++;
    }


 
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
}
