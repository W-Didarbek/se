    public class BankTransferPayment implements IPayment {
        private String bankName;
        private String recipient;

        public BankTransferPayment(String bankName, String recipient) {
            this.bankName = bankName;
            this.recipient = recipient;
        }

        @Override
        public void processPayment() {
            System.out.println("Processing bank transfer to: " + recipient + " via " + bankName);
        }

        @Override
        public boolean validatePaymentDetails() {
            return bankName != null && recipient != null;
        }

        @Override
        public String getTransactionStatus() {
            return "BankTransfer transaction status: SUCCESS";
        }
    }
