public class Greeter {
    public static void greet() {
        greet("friend");
    }

    public static void greet(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {
        greet(); // prints Hello, friend
        greet("Alice"); // prints Hello, Alice
    }
}
