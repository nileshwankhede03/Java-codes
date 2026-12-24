import java.util.*;
import java.util.Queue;

public class InterfaceDesignMethods {
    public static void main(String[] args) {
        Queue<String> tasks = new LinkedList<>();

        // Exception result wale methods (same kaam but result is diffn)
        // java.util.NoSuchElementException
        // System.out.println(tasks.remove());
        // System.out.println(tasks.element());
        // tasks.add("java");

        // 2. Special-Value-Based Methods

        // offer() - Insert element
        System.out.println(tasks.offer("React"));

        // poll() - Remove front element
        System.out.println(tasks.poll()); // null

        // peek() - Examine front element
        System.out.println(tasks.peek()); // null
    }
}
