import java.util.Arrays;
import java.util.List;

public class ArraysUC {
    public static void main(String[] args) {
        int[] numbers = { 5, 3, 8, 1 };

        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers)); // [1, 3, 5, 8] Natural Order

        List<String> fixedList = Arrays.asList("red", "green", "blue");

        System.out.println(fixedList.get(1)); // green
    }
}
