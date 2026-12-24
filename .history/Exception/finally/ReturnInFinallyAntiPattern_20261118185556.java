
public class ReturnInFinallyAntiPattern {
    static String risky() {
        try {
            return "from try";
        } catch (Exception e) {
            return "from finally";
        }
    }

    public static void main(String[] args) {
        System.out.println(risky()); // from finally, not "from try"
    }
}
