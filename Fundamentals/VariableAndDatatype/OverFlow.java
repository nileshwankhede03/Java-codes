
// Overflow detect karna ho to

// Java Math.addExact() aur Math.multiplyExact() provide karta hai.
// overflow detect karke: ArithmeticException dega Math.addExact()
// similarly, multiplication overflow hone par exception throw karta hai.

public class OverFlow {
    public static void main(String[] args) {
        int maxInt = 2_147_483_647;

        maxInt++;

        System.out.println(maxInt); // -2147483648 Ye Integer Overflow hai.
        // Lekin ye int ki range ke bahar hai.
        // Java error nahi deta.
        // Instead, value opposite end se continue hoti hai:

        // Isko bhi overflow / wrap-around behavior bolte hain.

        // 🧠 One-line rule

        // int ki maximum/minimum limit cross hui → Java error nahi deta, value wrap
        // around ho jaati hai.
        // Important: Ye behavior int, byte, short, long jaise integer types ke
        // arithmetic me relevant hai; Java floating-point types (float, double) ka
        // overflow behavior alag hota hai.

        int max = Integer.MAX_VALUE;
        System.out.println(max); // 2147483647
        int chkOverFlow = Math.addExact(max, 1);
        int chkOverFlow2 = Math.multiplyExact(max, 1);
        System.out.println(chkOverFlow);
        System.out.println(max + 1); // -2147483648, silently wraps around

        long safeMax = (long) Integer.MAX_VALUE;
        System.out.println(safeMax + 1); // 2147483648, correct, because long has more bits

        // System.out.println("Total: " + (a + b)); for arithematic use this approach
    }
}
