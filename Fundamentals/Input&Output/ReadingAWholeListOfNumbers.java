import java.util.Arrays;
import java.util.Scanner;

public class ReadingAWholeListOfNumbers {
    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);
        System.err.println("Enter array of Numbers : ");
        String[] input = sobj.nextLine().split(" ");

        System.out.println(Arrays.toString(input));
        int nums[] = new int[input.length];

        for (int i = 0; i < nums.length; i++) {
            nums[i] = Integer.parseInt(input[i]);
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }

        sobj.close();
    }
}