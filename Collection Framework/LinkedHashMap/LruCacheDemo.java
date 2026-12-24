import java.util.*;

class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    LruCache(int capacity) {
        super(16, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }
}

public class LruCacheDemo {
    public static void main(String[] args) {
        LruCache<Integer, String> cache = new LruCache<>(3);

        // put() var auto call hoto removeEldestEntry()
        cache.put(1, "a");
        cache.put(2, "b");
        cache.put(3, "c");

        cache.get(1); // touch 1, now most recently used -> [2,3,1]
        cache.put(4, "d"); // cache is full, evicts the least recently used entry

        System.out.println(cache.keySet()); // [3, 1, 4], entry 2 was evicted
    }
}
