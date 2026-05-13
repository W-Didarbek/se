public class CryptoPayment implements IPayment {
        private String walletAddress;
        private String transactionHash;

        public CryptoPayment(String walletAddress) {
            this.walletAddress = walletAddress;
            this.transactionHash = "TXN_" + System.currentTimeMillis();
        }

        @Override
        public void processPayment() {
            System.out.println("Processing crypto payment to wallet: " + walletAddress);
        }

        @Override
        public boolean validatePaymentDetails() {
            return walletAddress != null && walletAddress.startsWith("0x");
        }

        @Override
        public String getTransactionStatus() {
            return "Crypto transaction hash: " + transactionHash;
        }
    }
