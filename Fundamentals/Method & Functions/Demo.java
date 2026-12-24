public class Demo {

    // void: performs an action, returns nothing usable
    public static void printGreeting(String name) {
        System.out.println("Hello, " + name);
    }

    // non-void: computes and hands back an int
    public static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        printGreeting("Alice"); // just runs, produces no usable value
        int result = square(5); // the returned value is captured here
        System.out.println(result); // prints 25
    }
}
