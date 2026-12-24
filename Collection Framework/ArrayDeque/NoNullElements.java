import java.util.ArrayDeque;
import java.util.Deque;

public class NoNullElements {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("value");

        try {
            deque.addFirst(null); // throws NullPointerException immediately
        } catch (NullPointerException e) {
            System.out.println("ArrayDeque rejects null elements");
        }

    }
}
