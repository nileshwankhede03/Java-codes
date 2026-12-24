public class RethrowDemo {
    static void process(String input) {
        try {
            int value = Integer.parseInt(input);
            System.out.println("Processed : " + value);
        } catch (NumberFormatException e) {
            
        }
    }

    public static void main(String[] args) {

    }
}
