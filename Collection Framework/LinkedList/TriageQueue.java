import java.util.LinkedList;

public class TriageQueue {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();

        queue.addLast("Patient A (regular)");
        queue.addLast("Patient B (regular)");
        queue.addFirst("Patient C (urgent)"); // jumps straight to the front

        // System.out.println(queue); // [Patient C (urgent), Patient A (regular),
        // Patient B (regular)]

        if (!queue.isEmpty()) {
            System.out.println("Now treating: " + queue.removeFirst());
        }

    }
}
