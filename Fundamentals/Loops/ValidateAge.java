import java.util.Scanner;

public class ValidateAge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = -1;

        while (age < 0 || age > 120) {
            System.out.println("Enter a valid age (0-120):");
            age = scanner.nextInt();
        }

        System.out.println("Age accepted: " + age);

        scanner.close();
    }
}