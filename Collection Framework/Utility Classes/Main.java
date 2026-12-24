import java.util.Objects;

class Order {
    private final String customerId;

    Order(String customerId) {
        this.customerId = Objects.requireNonNull(customerId, "customerId must not be null");
    }
}

public class Main {
    public static void main(String[] args) {
        new Order(null); // throws NullPointerException: customerId must not be null
    }
}