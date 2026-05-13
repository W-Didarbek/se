// Интерфейс IPayment
public interface IPayment {
    void processPayment();
    boolean validatePaymentDetails();
    String getTransactionStatus();
}
