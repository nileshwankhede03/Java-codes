import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class RemoveVsPoll {
    public static void main(String[] args) {
        Queue<Integer> empty = new LinkedList<>();

        System.out.println(empty.poll()); // null, nothing to remove

        try {
            empty.remove(); // throws, queue is empty
        } catch (NoSuchElementException e) {
            System.out.println("remove() threw NoSuchElementException");

        }
    }
}
