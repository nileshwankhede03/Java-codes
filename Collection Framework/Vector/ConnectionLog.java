import java.util.Vector;

public class ConnectionLog {
    public static void main(String[] args) throws InterruptedException {
        Vector<String> log = new Vector<>();

        Runnable server1 = () -> log.add("server-1 connected");
        Runnable server2 = () -> log.add("server-2 connected");

        Thread t1 = new Thread(server1);
        Thread t2 = new Thread(server2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(log); // both entries present, never corrupted
        System.out.println(log.size()); // 2

    }
}
