import java.util.*;

public class Main {
    public static void main(String[] args) {
        Queue<Integer> jobs = new LinkedList<>();

        jobs.offer(10);
        jobs.offer(20);

        System.out.println(jobs.peek()); // 10, looks at the head without removing
        System.out.println(jobs.poll()); // 10, removes and returns the head
    }
}
