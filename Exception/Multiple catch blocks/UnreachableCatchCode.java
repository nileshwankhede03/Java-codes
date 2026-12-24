
public class UnreachableCatchCode {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            System.out.println("Generic: " + e.getMessage());
        } catch (ArithmeticException e) {
            // Compile error: exception ArithmeticException has already been caught
            System.out.println("Never reachable: " + e.getMessage());
        }
    }
}
