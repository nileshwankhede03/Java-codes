
public class RecursionDemo {
    static int countDown(int n) {
        return countDown(n + 1);
    }

    public static void main(String[] args) {
        try {
            countDown(0);
        } catch (StackOverflowError e) {
            System.out.println("Recursion went too deep: " + e.getClass().getSimpleName());
        }
    }
}
