
public class RaceConditionSolution {
    public static void main(String[] args) throws Exception {
        StringBuffer safe = new StringBuffer();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                safe.append("x");
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(safe.length()); // reliably 2000, every single time

    }
}