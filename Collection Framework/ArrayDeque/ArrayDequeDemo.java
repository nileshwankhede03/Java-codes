import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        Deque<Integer> numbers = new ArrayDeque<>();
        numbers.addFirst(20);
        numbers.addLast(30);
        numbers.addFirst(10);
        // numbers.addFirst(null); NA

        System.out.println(numbers); // [10, 20, 30]
    }
}
