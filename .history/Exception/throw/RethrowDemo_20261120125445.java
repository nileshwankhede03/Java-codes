public class RethrowDemo {
    static void process(String input) {
        try {
            int value = Integer.parseInt(input);
            System.out.println("Processed : " + value);
        } catch (NumberFormatException e) {
            System.out.println("Logging failure for input: " + input);
            throw e; // rethrow the same exception after logging it
        }
    }

    public static void main(String[] args) {
        process("abc");
    }
}
// Logging failure for input: abc
// Exception in thread "main" java.lang.NumberFormatException: For input string:
// "abc"