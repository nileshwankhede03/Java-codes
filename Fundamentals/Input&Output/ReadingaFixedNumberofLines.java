import java.util.Scanner;

public class ReadingaFixedNumberofLines {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.err.println("Enter size : ");
        int n = scanner.nextInt();

        System.out.println("Enter numbers : ");
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += scanner.nextInt();
        }

        System.out.println(sum);

        scanner.close();
    }
}
