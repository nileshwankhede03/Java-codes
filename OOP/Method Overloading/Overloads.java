public class Overloads {
    public static void show(long x) {
        System.out.println("long: " + x);
    }

    public static void show(Integer x) {
        System.out.println("Integer: " + x);
    }

    public static void show(int... x) {
        System.out.println("Varargs : ");
    }

    public static void main(String[] args) {
        show(5); // prints "long: 5"
        // int 5 widens to long before it is ever considered for
        // boxing to Integer or matching the varargs overload
    }
}
/*
 * Java Method Overloading Resolution Order:
 * 1. Exact Match
 * 2. Widening
 * 3. Autoboxing
 * 4. Varargs
 * लक्षात ठेवा: Java Compiler पहिल्यांदा मिळालेला योग्य match निवडतो. त्यामुळे
 * Widening ने match मिळाल्यानंतर Autoboxing किंवा Varargs तपासले जात नाहीत.
 */