/*
Example 1:

Input:
6 3
9 4 -6 0 7 12

Output:
4
9 -6 0 12

Explanation: 9, -6, 0 and 12 divide evenly by 3.
*/

import java.util.Scanner;
import java.util.function.IntPredicate;

public class MultipleOfK {
    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);

        int n = sobj.nextInt();
        int k = sobj.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sobj.nextInt();
        }

        // Lambda Expression
        IntPredicate isMultiple = (value) -> value % k == 0;

        int count = 0;

        for (int num : arr) {
            if (isMultiple.test(num)) {
                count++;
                System.out.print(num + " ");
            }
        }

        System.out.println("\nCount: " + count);

        sobj.close();
    }
}
