public class PrimitiveDemo {
    public static void tryToDouble(int n) {
        n = n * 2;
        System.out.println("Inside method: " + n);
    }

    public static void main(String[] args) {
        int x = 5;
        tryToDouble(x);
        System.out.println("After call: " + x);

    }
}
