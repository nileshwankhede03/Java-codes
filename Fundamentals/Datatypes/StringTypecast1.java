// Number ko String me convert tab karte hain jab

// User ko display karna ho.
// Message banana ho.
// File me text likhna ho.

public class StringTypecast1 {
    public static void main(String[] args) {
        // Example 1 (Display)
        int marks = 91;
        System.out.println("Marks: " + marks); // Marks: 91
        // Yaha Java internally 95 ko String bana deta hai.

        // Example 2 (Message)
        int age = 23;
        String msg = "Age is : " + age;
        System.out.println(msg);

        // Java Number ko String banane ke 2 common ways deta hai.

        // 1. + Operator
        // 2. String.valueOf()

        // String.valueOf() is the explicit, intention-revealing way to convert any
        // primitive into its String form.

        int score = 90;

        String viaConcat = "" + score; // concatenation trick
        String viaValueOf = String.valueOf(score); // explicit and clearer (prefer)
        String viaToString = Integer.toString(score); // wrapper class method

        System.out.println(viaConcat); // 90
        System.out.println(viaValueOf); // 90
        System.out.println(viaToString); // 90

        // Writing "" + score works, but it hides the intent behind an operator that
        // looks like arithmetic. String.valueOf(score) says exactly what is happening,
        // and it is the convention most Java style guides and codebases prefer.

        String text = "abc";
        try {
            int value = Integer.parseInt(text);
            System.out.println(value);
        } catch (NumberFormatException e) {
            System.out.println("Not a valid number: " + text);
        }

        // Note : Once any + touches a String, everything after it becomes string concatenation instead of arithmetic.

        System.out.println(10 + "20" + 30);

        // Left → Right
        // Jab tak String nahi aayi
        // ↓
        // Math chalega
        // ↓
        // Jaise hi String aa gayi
        // ↓
        // Baaki sab Concatenation

        // Common bug
        // A line like System.out.println("Total: " + a + b), when you meant to print the sum a + b, actually concatenates a and b as separate text. Wrap the arithmetic in parentheses: System.out.println("Total: " + (a + b)).
    }
}
