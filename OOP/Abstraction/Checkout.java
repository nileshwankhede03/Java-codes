
abstract class PaymentProcessor {
    abstract boolean pay(double amount);
}

class CreditCardProcessor extends PaymentProcessor {
    @Override
    boolean pay(double amount) {
        System.out.println("Charging credit card: " + amount);
        return true;
    }
}

class PayPalProcessor extends PaymentProcessor {
    @Override
    boolean pay(double amount) {
        System.out.println("Redirecting to PayPal for: " + amount);
        return true;
    }
}

public class Checkout {
    void completeOrder(PaymentProcessor processor, double amount) {
        if (processor.pay(amount)) {
            System.out.println("Order confirmed.");
        }
    }
}
