
public class IfDemo {
    public static void main(String[] args) {
        // Beginner Bug 😵
        int age = 15;

        if (age >= 18)
            System.out.println("You can vote.");
            System.out.println("Welcome to the voting system.");

        // Java actually असे पाहते: म्हणून second statement नेहमी execute होईल.
        // if (age >= 18)
        //     System.out.println("You can vote.");

        // System.out.println("Welcome to the voting system.");

        boolean isWeekend = false;

        if (isWeekend)
            System.out.println("Sleep in");
            System.out.println("Go for a walk"); // NOT part of the if, runs always

        System.out.println("Done");

        int balance = -50;

        if (balance < 0); // bug: this semicolon ends the if statement here
        {
            System.out.println("Account is overdrawn"); // runs every time
        }
    }
}

// कारण Java असे पाहते:
// if (age >= 18)
//     ; // Do nothing

// {
//     System.out.println("Eligible to vote");
// }

// म्हणून second block नेहमी execute होतो.

// Golden Rules 🏆
// Condition → Must return boolean

// true  → Run if body

// false → Skip if body

// Without {} → Only one statement controlled

// Extra ; → Creates empty if body ❌

// Best Practice → Always use {}