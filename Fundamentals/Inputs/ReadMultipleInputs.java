import java.util.Scanner;
// Easy Visual 🧠
// हे:
// 3 7 5
// हे:
// 3
// 7
// 5
// आणि हे:
// 3    7        5
// सगळे Scanner साठी basically equivalent आहेत.
// 3 | 7 | 5

// Scanner साठी:

// Space
// Tab
// Newline

// हे सर्व फक्त tokens मधील separators आहेत.
public class ReadMultipleInputs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Sum: " + (a + b));

        scanner.close();
    }
}
