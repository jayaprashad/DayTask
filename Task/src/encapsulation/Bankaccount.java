
package encapsulation;

public class Bankaccount {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        Bankaccount b = new Bankaccount();
        b.deposit(1000.50);
        System.out.println("Current Balance: ₹" + b.getBalance());
    }
}

