import java.util.Scanner;

public class MenuPrompt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: 500 dollars");
                    break;
                case 2:
                    System.out.println("Deposit successful");
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, try again");
            }
        } while (choice != 3);

        scanner.close();
    }
}