import java.util.Arrays;

public class tempCodeRunnerFile {
    public static void main(String[] args) {
        int[] numbers = { 10, 20, 30 };

        for (int num : numbers) {
            num = num * 2;
            System.out.println(num);
        }

        System.out.println(Arrays.toString(numbers));
    }
}