
public class MethodException {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (Throwable t) {
            System.out.println("Caught : " + t.getMessage());
            System.out.println("Class : " + t.getClass().getName());
        }
    }
}
// Caught : / by zero
// Class : java.lang.ArithmeticException
