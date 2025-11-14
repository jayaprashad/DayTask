public class PaymentSystem {
    public static void main(String[] args) {
        String cardNumber = "12345"; // wrong card number
        try {
            if (cardNumber.length() < 16) {
                throw new InvalidCardException("Card number must be 16 digits!");
            }
            System.out.println("Payment processed successfully.");
        } catch (InvalidCardException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
