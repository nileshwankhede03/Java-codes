
// 1. = sirf value store nahi karta
// Normally:
// int x;
// x = 10; Hum sochte hain: 10 ko x me store karo.
// But Java me assignment ka result bhi assigned value hota hai.
// int x;

// System.out.println(x = 10);
// x = 10
//  ↓
// x ko 10 mila
//  ↓
// expression ka result bhi 10

// 2. Isliye = larger expression me use ho sakta hai
// int x;

// if ((x = 10) > 5) {
//     System.out.println(x);
// }

// Most common use: while loop
// int value;

// while ((value = getValue()) != -1) {
//     System.out.println(value);
// }

// = variable me value store karta hai, aur simultaneously wahi assigned value expression ke result ke roop me return karta hai.

import java.util.Scanner;

public class AssignmentAsAnExpression {
    public static void main(String[] args) {
        // int x;

        // x = 10;

        // System.out.println(x); // internally System.out.println(x = 10);

        // int value;
        // if ((value = 10) > 5) {
        // System.out.println("Inside if condition : " + value);
        // }

        // Scanner scanner = new Scanner(System.in);

        // String line;
        // the assignment (line = scanner.nextLine()) evaluates to the assigned value
        // while (!(line = scanner.nextLine()).equals("quit")) {
        // System.out.println("You typed: " + line);
        // }

        double[] prices = { 249.50, 89.00, 15.75 };
        double total = 0;

        for (double price : prices) {
            total += price;
        }

        System.out.println("Cart total: " + total); // 354.25

    }
}
