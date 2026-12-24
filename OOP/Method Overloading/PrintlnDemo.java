public class PrintlnDemo {
    public static void main(String[] args) {
        System.out.println(42); // resolves to println(int)
        System.out.println("hello"); // resolves to println(String)
        System.out.println(true); // resolves to println(boolean)
        System.out.println(3.14); // resolves to println(double)
    }
}