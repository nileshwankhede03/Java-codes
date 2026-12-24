import java.util.Scanner;

public class InputParsingDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        String input = scanner.nextLine();

        int age;
        try {
            age = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println(input + " is not a valid number, defaulting to 0.");
            age = 0;
        }

        System.out.println("Age recorded as: " + age);

    }
}
