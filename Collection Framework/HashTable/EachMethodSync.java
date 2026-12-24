import java.util.Hashtable;
import java.util.Map;

public class EachMethodSync {
    public static void main(String[] args) {
        Map<String, Integer> counters = new Hashtable<>();
        counters.put("hits", 0);

        // Safe to call from multiple threads without any external synchronization,
        // Hashtable's own internal locking prevents corruption.

        Runnable increment = () -> {
            synchronized (counters) {
                counters.put("hits", counters.get("hits") + 1);
            }
        };
    }
}
