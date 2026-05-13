public class CreditCardPayment implements IPayment {
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment for: " + cardHolder);
    }

    @Override
    public boolean validatePaymentDetails() {
        return cardNumber != null && cardNumber.length() == 16;
    }

    @Override
    public String getTransactionStatus() {
        return "CreditCard transaction status: SUCCESS";
    }
}