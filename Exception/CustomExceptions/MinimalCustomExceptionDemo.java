
class InvalidCouponException extends RuntimeException {
    InvalidCouponException(String message) {
        super(message);
    }
}

public class MinimalCustomExceptionDemo {
    static void applyCoupon(String code) {
        if (!code.startsWith("SAVE")) {
            throw new InvalidCouponException("Coupon code not recognized: " + code);
        }

        System.out.println("Coupon applied: " + code);
    }

    public static void main(String[] args) {
        applyCoupon("XYZ123");
    }
}

// Exception in thread "main" InvalidCouponException: Coupon code not
// recognized: XYZ123