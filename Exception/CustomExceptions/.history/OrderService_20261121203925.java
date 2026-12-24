
class OrderNotFoundException extends Exception { // checked
    OrderNotFoundException(String msg) {
        super(msg);
    }
}

class InvalidCouponException extends RuntimeException { // unchecked
    InvalidCouponException(String message) {
        super(message);
    }
}

public class OrderService {
    void findOrder(String orderId) throws OrderNotFoundException {
        // callers of findOrder must catch OrderNotFoundException or declare it
        // themselves
    }

    void applyCoupon(String code) {
        // callers of applyCoupon are never forced to catch InvalidCouponException

    }
}