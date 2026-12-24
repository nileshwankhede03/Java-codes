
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

/**
 * OrderService
 */
public class OrderService {

    
}