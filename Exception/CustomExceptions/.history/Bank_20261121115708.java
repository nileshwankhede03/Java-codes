
public class Bank {
    static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
    }

    public static void main(String[] args) {

    }
}