
import java.util.Arrays;

public class SortMethod {
    public static void main(String[] args) {
        int[] numbers = { 5, 2, 8, 1, 9 };

        // Arrays.sort(numbers);
        // 2nd Approach for array (arg,start (Index), end + 1 (index))

        Arrays.sort(numbers, 1, 4);

        for (int i : numbers) {
            System.out.println(i);
        }
    }
}
