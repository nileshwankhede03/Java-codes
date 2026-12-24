public class Order {
    private final String orderId;

    public Order(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
    // No setOrderId method exists: orderId is readable but never
    // changeable from outside the class once the object is created
}

/*

*/