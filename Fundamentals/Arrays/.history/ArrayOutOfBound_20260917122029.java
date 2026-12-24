public class ArrayOutOfBound {
    public static void main(String[] args) {
        int[] numbers = { 10, 20, 30 };

        try {
            System.out.println(numbers[3]); // valid indices here are 0, 1, 2
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
