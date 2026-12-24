
public class BasicFinallyDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try");
            int result = 10 / 2;
            System.out.println("Result: " + result);
        } finally {
            System.out.println("Inside finally, always runs");
        }
    }
}
