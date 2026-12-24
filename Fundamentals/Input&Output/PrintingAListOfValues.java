import java.util.Arrays;

public class PrintingAListOfValues {
    public static void main(String[] args) {
        int[] nums = { 5, 2, 9, 1 };

        System.out.println(Arrays.toString(nums));

        for (int i : nums) {
            System.out.print(i + " ");
        }
        System.err.println();

        String result = "";
        for (int i = 0; i < nums.length; i++) {
            result += nums[i];

            if (i < nums.length - 1) {
                result += ", ";
            }
        }

        System.out.println(result);
    }
}
