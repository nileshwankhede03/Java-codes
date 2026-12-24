
public class FinallySwallowsExceptionDemo {
    static String risky() {
        try {
            throw new RuntimeException("Something went wrong");
        } finally {
            return -1; // the RuntimeException above is discarded, it never propagates
        }
    }

    public static void main(String[] args) {
        System.out.println(risky()); // -1, the exception never reaches here
    }
}
