import java.util.Arrays;
import java.util.Scanner;

public class SortByDistanceFromZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr, (a, b) -> {
            int result = Integer.compare(Math.abs(a), Math.abs(b));
            if (result == 0) {
                return Integer.compare(a, b);
            }
            return result;
        });

        // Print sorted array
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
