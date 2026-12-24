import java.io.PrintStream;

// public final class System {
//     public static PrintStream out;
// }

public class DemoSystem {
    public static void main(String[] args) {
        PrintStream out = System.out;
        out.println("System.out is a PrintStream");
    }
}
// System.out : object/reference hai, method nahi.

// System
//  ↓
// class

// out
//  ↓
// PrintStream object/reference

// println()
//  ↓
// PrintStream ka method