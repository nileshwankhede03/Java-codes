
class InsufficientBalanceException extends RuntimeException {
    private final double requestedAmount;
    private final double availableBalance;

    InsufficientBalanceException(double requestedAmount, double availableBalance) {
        super("Cannot withdraw " + requestedAmount + ", only " + availableBalance + " available");
        this.requestedAmount = requestedAmount;
        this.availableBalance = availableBalance;
    }

    double getRequestedAmount() {
        return requestedAmount;
    }

    double getAvailableBalance() {
        return availableBalance;
    }
}

class BankAccount {
    private double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {
        if (amount > balance) {
            throw new InsufficientBalanceException(amount, balance);
        }

        balance -= amount;
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(100.0);

        try {
            account.withdraw(250.0);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
            double shortfall = e.getRequestedAmount() - e.getAvailableBalance();
            System.out.println("You are short by: " + shortfall);
        }
    }
}
