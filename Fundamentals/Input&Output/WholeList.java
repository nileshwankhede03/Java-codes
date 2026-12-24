import java.util.*;

public class WholeList {
    public static void main(String[] args) {
        int[] nums = { 5, 2, 9, 1 };

        System.out.println(Arrays.toString(nums));

        for (int i : nums) {
            System.out.print(i + " ");
        }

        System.out.println();

        String res = "";
        for (int i = 0; i < nums.length; i++) {
            res += nums[i];

            if (i < nums.length - 1) {
                res += ", ";
            }
        }
        System.out.println(res);
    }
}
