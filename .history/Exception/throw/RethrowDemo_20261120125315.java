public class RethrowDemo {
    static void process(String input) {
        try {
            int value = Integer.parseInt(input);
            System.out.println("Processed : " + value);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static void main(String[] args) {

    }
}
