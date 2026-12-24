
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

    }
}