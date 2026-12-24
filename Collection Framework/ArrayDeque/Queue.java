import java.util.ArrayDeque;
import java.util.Deque;

public class Queue {
    public static void main(String[] args) {
        Deque<String> supportTickets = new ArrayDeque<>();

        supportTickets.offer("Ticket 101");
        supportTickets.offer("Ticket 102");
        supportTickets.offer("Ticket 103");

        System.out.println(supportTickets.poll()); // Ticket 101, oldest ticket handled first
    }
}
