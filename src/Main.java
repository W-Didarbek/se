
public class Main {
    public static void main(String[] args) {
        // Пользователь выбирает метод оплаты
        IPayment payment1 = PaymentFactory.createPayment("credit", "1234567812345678", "John Doe");
        IPayment payment2 = PaymentFactory.createPayment("ewallet", "PayPal");
        IPayment payment3 = PaymentFactory.createPayment("bank", "Halyk Bank", "Aibek Nurlan");
        IPayment payment4 = PaymentFactory.createPayment("crypto", "0xABC123DEF456");

        // Обработка платежей
        for (IPayment payment : new IPayment[]{payment1, payment2, payment3, payment4}) {
            if (payment.validatePaymentDetails()) {
                payment.processPayment();
                System.out.println(payment.getTransactionStatus());
            } else {
                System.out.println("Validation failed!");
            }
            System.out.println("---");
        }
    }
}