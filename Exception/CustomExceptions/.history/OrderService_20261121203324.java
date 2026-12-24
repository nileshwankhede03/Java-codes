
class OrderNotFoundException extends Exception { // checked
    OrderNotFoundException(String msg) {
        super(msg);
    }
}

class InvalidCouponException extends RuntimeException {
    InvalidCouponException(String message) {
        super(message);
    }
}