public class RethrowDemo {
    static void process(String input) {
        try {
            int value = Integer.parseInt(input);
            System.out.println("Processed : " + value);
        } catch (NumberFormatException e) {
            System.out.println("Logging failure for input: " + input);
            throw e;
        }
    }

    public static void main(String[] args) {

    }
}
