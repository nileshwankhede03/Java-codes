
public class Topic2 {
    public static void main(String[] args) {
        try {
            System.out.println("Before");
            int[] arr = new int[3];
            System.out.println(arr[5]); // throws here
            System.out.println("After the failing line, never printed");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Continues after the whole try-catch");

    }
}
