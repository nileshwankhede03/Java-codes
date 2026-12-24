import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class PeekVsElement {
    public static void main(String[] args) {
        Queue<Integer> empty = new LinkedList<>();

        System.out.println(empty.peek()); // null, nothing to look at

        try {
            empty.element(); // throws, queue is empty
        } catch (NoSuchElementException e) {
            System.out.println("element() threw NoSuchElementException");
        }
    }
}
