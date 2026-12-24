import java.util.ArrayDeque;
import java.util.Deque;

public class Introduction {
    public static void main(String[] args) {
        Deque<Integer> numbers = new ArrayDeque<>();
        numbers.addFirst(20);
        numbers.addLast(30);
        numbers.addFirst(10);

        System.out.println(numbers); // [10, 20, 30], addFirst and addLast build from opposite ends
    }
}