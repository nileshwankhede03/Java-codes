
public class PropagationDemo {
    static void level3() {
        int[] arr = new int[2];
        System.out.println(arr[5]); // throws here, uncaught in this method
    }

    static void level2() {
        level3(); // no try-catch here either
    }

    static void level1() {
        level2(); // no try-catch here either
    }

    public static void main(String[] args) {
        level1();
        System.out.println("This line is never reached");
    }
}
