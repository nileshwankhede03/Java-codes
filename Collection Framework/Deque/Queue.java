import java.util.ArrayDeque;
import java.util.Deque;

public class Queue {
    public static void main(String[] args) {
        Deque<String> ticketLine = new ArrayDeque<>();
        ticketLine.offer("Ann"); // same as offerLast
        ticketLine.offer("Ben");
        ticketLine.offer("cid");

        System.out.println(ticketLine.poll()); // Ann, same FIFO order as plain Queue

    }
}
