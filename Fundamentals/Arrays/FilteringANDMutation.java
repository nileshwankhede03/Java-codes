
public class FilteringANDMutation {

    static void doubleInPlace(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2;
        }
    }

    public static int[] filterEvens(int[] values) {
        int count = 0;
        for (int value : values) {
            if (value % 2 == 0)
                count++;
        }

        int[] result = new int[count];
        int index = 0;
        for (int value : values) {
            if (value % 2 == 0) {
                result[index++] = value;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] original = { 1, 2, 3, 4, 5, 6 };

        int[] evens = filterEvens(original);
        System.out.println(java.util.Arrays.toString(evens)); // [2, 4, 6]

        doubleInPlace(original);
        System.out.println(java.util.Arrays.toString(original)); // [2, 4, 6, 8, 10, 12]
    }
}
