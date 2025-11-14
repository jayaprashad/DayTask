public class ATM {
    public static void main(String[] args) {
        int balance = 5000;
        int withdrawAmt = 7000;

        try {
            if (withdrawAmt > balance) {
                throw new InsufficientFundsException("Not enough balance!");
            }
            System.out.println("Withdrawal Successful.");
        } catch (InsufficientFundsException e) {
            System.out.println("Alert: " + e.getMessage());
        }
    }
}
