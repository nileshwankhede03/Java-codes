public class ReturnInFinallyAntiPattern {
    static String risky() {
        try {
            return "from try";
        } finally {
            return "from finally"; // silently overrides the try's return value
        }
    }

    public static void main(String[] args) {
        System.out.println(risky()); // from finally, not "from try"
    }
}