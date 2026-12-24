
public class ThrowStopsExecutionDemo {
    static void check(int value) {
        System.out.println("Checking : " + value);

        if (value == 0) {
            throw new ArithmeticException("value can not be zero");
        }

        System.out.println("This line never runs when value is 0");
    }

    public static void main(String[] args) {
        try {
            check(0);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
