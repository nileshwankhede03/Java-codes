import java.util.ArrayDeque;
import java.util.Deque;

public class EightCoreMethods {
    public static void main(String[] args) {
        Deque<String> letters = new ArrayDeque<>();

        letters.addFirst("b");
        letters.addLast("c");
        letters.addFirst("a");
        System.out.println(letters); // [a, b, c]

        System.out.println(letters.pollFirst()); // a, removes from the head
        System.out.println(letters.pollLast()); // c, removes from the tail
    }
}
