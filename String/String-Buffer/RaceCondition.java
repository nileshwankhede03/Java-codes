// याचे कारण म्हणजे दोन्ही Threads एकाच वेळी त्याच Unsynchronized Internal Buffer मध्ये बदल करण्याचा प्रयत्न करतात.
// या परिस्थितीला Race Condition म्हणतात.

public class RaceCondition {
    public static void main(String[] args) throws Exception {
        StringBuilder unsafe = new StringBuilder();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++)
                unsafe.append("x");
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(unsafe.length());
        // Expected 2000, but the actual result is unreliable, it can come out lower,
        // or occasionally throw an exception, because the two threads raced on the
        // same unsynchronized internal buffer

    }
}
