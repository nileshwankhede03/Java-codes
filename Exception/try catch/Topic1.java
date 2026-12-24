
public class Topic1 {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }

        System.out.println("Program continues normally");

        // Cannot divide by zero: / by zero
        // Program continues normally
    }
}
