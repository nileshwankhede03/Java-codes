// System.out vs System.err
// Dono PrintStream objects hain:
// System
//  ├── out → normal output
//  └── err → error/warning output

// Dono ke paas same methods hain:
// print()
// println()
// printf()

// System.err.println("Database connection failed"); 
// Error, warning ya debugging information ke liye:

// Common Mistakes
// 1. print() repeatedly
//    → output same line me chipak jayega

// 2. %n
//    → printf / String.format ke liye

//    \n
//    → String literal ke andar newline

// 3. System.err
//    → errors/warnings ke liye

//    System.out
//    → normal program output

// 4. println(object)
//    → object ka toString() use hota hai
//    → proper toString() nahi hai to unreadable output mil sakta hai

// Sabse important concept:
// System.out.println(s);
// Actually println() ko Student object diya gaya hai. Java us object ko String representation me convert karne ke liye toString() mechanism use karta hai. Isi wajah se custom classes me toString() override karna useful hota hai.
public class FormattedOutputX {
    public static void main(String[] args) {
        System.out.println("User: Nilesh");
        System.err.println("WARNING: Database is slow");
        System.out.println("Age: 22");

        // internally:
        // stdout:
        // User: Nilesh
        // Age: 22

        // stderr:
        // WARNING: Database is slow
        // Dono streams separate hain.

        // Ye separation important kyun hai?

        // Suppose tum program ka output file me save kar rahe ho:

        // program → output.txt

        // Tum chahte ho output.txt me sirf actual result aaye:

        // User: Nilesh
        // Age: 22

        // Agar error messages bhi same stream me hote, to file ka actual output
        // corrupt/mix ho sakta tha:
        // User: Nilesh
        // WARNING: Database is slow
        // Age: 22

        // Isliye convention hai:
        // System.out → actual result
        // System.err → errors / warnings / diagnostics
    }
}

// public class ErrDemo {
// public static void main(String[] args) {
// System.out.println("Processing record 42");
// System.err.println("Warning: record 42 is missing a timestamp");
// }
// }

// Normally terminal par dono dikhenge:

// Processing record 42
// Warning: record 42 is missing a timestamp

// Lekin maan lo tum program ko aise run karte ho:

// java ErrDemo > out.txt

// Yaha > ka meaning hai:

// Standard output (System.out) ko out.txt me bhejo.

// Ab kya hoga?

// System.out:

// System.out.println("Processing record 42");

// ➡️ out.txt me chala jayega.

// out.txt:

// Processing record 42

// System.err:

// System.err.println("Warning: record 42 is missing a timestamp");

// ➡️ file me nahi jayega.

// Ye terminal par hi dikhega:

// Warning: record 42 is missing a timestamp

// Java Program
// |
// ┌────────┴────────┐
// ↓ ↓
// System.out System.err
// (stdout) (stderr)
// ↓ ↓
// out.txt Terminal

// 🧠 Important
// System.out → stdout → > out.txt → file
// System.err → stderr → > out.txt → terminal

// Agar stderr bhi file me bhejna ho, shell me alag redirection syntax use karte
// hain:

// java ErrDemo > out.txt 2> err.txt

// Then:

// out.txt
// → Processing record 42

// err.txt
// → Warning: record 42 is missing a timestamp

// So real-world benefit ye hai ki actual program output aur errors ko
// independently capture/filter kar sakte ho.