import java.util.ArrayDeque;
import java.util.Deque;

public class Stack {
    public static void main(String[] args) {
        Deque<String> browserBack = new ArrayDeque<>();
        browserBack.push("home.html");
        browserBack.push("products.html");
        browserBack.push("checkout.html");

        System.out.println(browserBack.pop()); // checkout.html, most recently visited page first
    }
}
