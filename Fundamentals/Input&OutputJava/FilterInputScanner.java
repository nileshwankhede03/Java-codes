// hasNextInt()     → next token int hai?
// hasNextDouble()  → next token double hai?
// hasNext()        → koi next token hai?
// hasNextLine()    → koi next line hai?
// returns true/false

// Note : Scanner always main ke top pe chahiye

import java.util.Scanner;

public class FilterInputScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // chk int aahe ka input
        // boolean entry = sc.hasNextInt(); // takes input in entry
        // System.out.println(entry);

        System.out.print("Enter a number: ");

        if (sc.hasNextInt()) {
            int number = sc.nextInt(); // Scans the next token of the input as an int.

            System.out.println("You entered: " + number);
        } else {
            System.out.println("That's not an integer!");
        }

        sc.close();
    }
}
