import java.util.Vector;

public class Synchronised {
    public static void main(String[] args) {
        Vector<Integer> counters = new Vector<>();

        Runnable addTask = () -> {
            for (int i = 0; i < 1000; i++) {
                counters.add(i);
            }
        };

        Thread t1 = new Thread(addTask);
        Thread t2 = new Thread(addTask);

        t1.start();
        t2.start();

    }
}
