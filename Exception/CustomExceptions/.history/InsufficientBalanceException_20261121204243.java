public class InsufficientBalanceException extends RuntimeException {
    private final double requestedAmount;
    private final double availableBalance;

    InsufficientBalanceException(double requestedAmount ,double availableBalance ){
        this.requestedAmount = requestedAmount;
        this.availableBalance = availableBalance;
    }

    
}
