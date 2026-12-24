import javax.annotation.processing.Generated;

public class InsufficientBalanceException extends RuntimeException {
    private final double requestedAmount;
    private final double availableBalance;

    InsufficientBalanceException(double requestedAmount, double availableBalance) {
        super("Cannot withdraw " + requestedAmount + ", only " + availableBalance + " available");

        this.requestedAmount = requestedAmount;
        this.availableBalance = availableBalance;
    }

    double getRequestedAmout() {
        return requestedAmount;
    }

    double getAvailableBalance() {
        return availableBalance;
    }
}
