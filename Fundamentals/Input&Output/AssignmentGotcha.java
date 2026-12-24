
// 1. Simple Assignment
// The = operator takes the value on its right side and stores it into the variable on its left side. 
// The variable must already be declared with a compatible type before you can assign to it.
// Assignment in Java always flows in one direction: right side evaluated first, then stored into the left side.

// 🧠 Golden Rule
// Compound assignment always converts the result back to the original type of the left-side variable.

// 4. Chained Assignment
// Assignment is itself an expression that evaluates to the value being assigned, which means you can chain several assignments together in a single statement. Java evaluates a chain like a = b = c = 5 from right to left: c gets 5 first, then b gets the value of c, then a gets the value of b.

// Every variable in the chain ends up holding the same value, but the assignments happen right to left, not left to right.

public class AssignmentGotcha {
    public static void main(String[] args) {
        // Assignment Operator
        // +=, -=, *=, /=, and %=
        // first computed the value then Assignment hoti hai

        // Now see Gotcha

        // byte x = 5;
        // x = x + 1; // error: incompatible types: possible lossy conversion from int
        // to byte
        // System.out.println(x);

        // because 5 is int and here (byte + int ) so compile time error aa raha hai
        // we can use compound assignment

        byte x = 5;
        x += 1; // here, (byte) x + 1 , implicit typecasting mule no error
        System.out.println(x); // 6

        int age;
        age = 25;
        System.out.println(age); // 25

        int score = 10; // declaration and assignment combined
        score = score + 1; // reads score, adds 1, stores it back
        System.out.println(score); // 11

        int a, b, c;
        a = b = c = 5;
        System.out.println(a + " " + b + " " + c); // 5 5 5
        // Aur yaad rakho:
        // Assignment expression ka result assigned value hota hai.
    }
}
