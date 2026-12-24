
public class Arithematic {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println("Division TRAPS");
        System.out.println("2 Integers div will cut decimal part");
        System.out.println(a / b); // 3.3333333

        // Agar ek bhi operand float or double hai then java Integer Division nahi
        // karega.
        // Floating point division karega.

        double value1 = 10.0;
        int value2 = 3;

        System.out.println(value1 / value2); // Ek operand double hai. Bas itna hi kaafi hai.
        System.out.println(7 / 2); // 3 , integer division truncates
        System.out.println(7.0 / 2); // 3.5 , one operand is a double
        System.out.println(7 / 2.0); // 3.5 , same rule applies
        System.out.println((double) 7 / 2); // 3.5 , explicit cast forces it
    }
}
// Rule : "Cast before divide, not after divide."
// (double) total / count   // ✅ Correct
// (double) (total / count) // ❌ Too late, decimal pehle hi lose ho chuka hai
// A very common bug is computing an average like total / count when both are
// int variables. If total is 10 and count is 3, the result is 3, not 3.33. Cast
// at least one operand to double before dividing, for example (double) total /
// count, to get a correct fractional average.