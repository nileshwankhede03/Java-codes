public class ArrayOutOfBound {
    public static void main(String[] args) {
        int[] numbers = { 10, 20, 30 };

        try {
            System.out.println();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
