public class PaymentFactory {
    public static IPayment createPayment(String type, String... params) {
        switch (type.toLowerCase()) {
            case "credit":
                return new CreditCardPayment(params[0], params[1]);
            case "ewallet":
                return new EWalletPayment(params[0]);
            case "bank":
                return new BankTransferPayment(params[0], params[1]);
            case "crypto":
                return new CryptoPayment(params[0]);
            default:
                throw new IllegalArgumentException("Unknown payment type: " + type);
        }
    }
}