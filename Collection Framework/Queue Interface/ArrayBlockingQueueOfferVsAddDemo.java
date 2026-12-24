import java.util.concurrent.ArrayBlockingQueue;

public class ArrayBlockingQueueOfferVsAddDemo {
    public static void main(String[] args) {
        ArrayBlockingQueue<String> bounded = new ArrayBlockingQueue<>(2);

        bounded.offer("A");
        bounded.offer("B");

        boolean accepted = bounded.offer("C");
        System.out.println(accepted); // false

        bounded.add("D"); // IllegalStateException

    }
}
