import java.util.concurrent.ArrayBlockingQueue;

public class AddVsOffer {
    public static void main(String[] args) {
        ArrayBlockingQueue<String> bounded = new ArrayBlockingQueue<>(2);
        bounded.offer("a");
        bounded.offer("b");

        boolean accepted = bounded.offer("c"); // false, capacity reached, no exception
        System.out.println(accepted); // false

        bounded.add("d"); // throws IllegalStateException, queue is full

    }
}
