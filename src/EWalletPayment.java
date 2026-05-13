public class EWalletPayment implements IPayment {
    private String walletId; // PayPal, Apple Pay и т.д.

    public EWalletPayment(String walletId) {
        this.walletId = walletId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing e-wallet payment via: " + walletId);
    }

    @Override
    public boolean validatePaymentDetails() {
        return walletId != null && !walletId.isEmpty();
    }

    @Override
    public String getTransactionStatus() {
        return "EWallet transaction status: SUCCESS";
    }
}