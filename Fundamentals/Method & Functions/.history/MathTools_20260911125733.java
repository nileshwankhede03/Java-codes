
public class MathTools {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3)); // uses the two-int version
        System.out.println(add(2, 3, 4)); // uses the three-int version
        System.out.println(add(2.5, 3.5)); // uses the double version
    }
}