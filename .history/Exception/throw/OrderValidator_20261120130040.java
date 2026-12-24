public class OrderValidator {
    static void validateOrder(int quantity, double price, String customerId) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("customerId is required");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive, got " + quantity);
        }

        if (price < 0) {
            throw new IllegalArgumentException("price cannot be negative, got " + price);
        }

        System.out.println("Order valid: " + quantity + " units at " + price + " for customer " + customerId);

    }

    public static void main(String[] args) {
        validateOrder(3, 19.99, "cust-101");
        validateOrder(-1, 19.99, "cust-101");
    }
}

// Order valid: 3 units at 19.99 for customer cust-101
// Exception in thread "main" java.lang.IllegalArgumentException: quantity must
// be positive, got -1