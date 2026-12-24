import java.util.Arrays;

public class ReadOnlyIteration {
    public static void main(String[] args) {
        int[] numbers = { 1, 2, 3 };

        for (int num : numbers) {
            num *= 2;
        }

        System.out.println(Arrays.toString(numbers));

    }
}

