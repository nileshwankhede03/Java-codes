
import java.util.*;
import java.util.Queue;

public class InterfaceDesignMethodsX {
    public static void main(String[] args) {
        Queue<Integer> tasks = new LinkedList<>();

        tasks.offer(1); // preferred insertion style
        tasks.add(2); // equivalent here, LinkedList carries no capacity limit

        System.out.println(tasks.peek()); // 1, looks without removing
        System.out.println(tasks.poll()); // 1, removes and returns it
        System.out.println(tasks); // [2]

    }
}