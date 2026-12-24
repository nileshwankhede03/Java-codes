import java.util.HashMap;
import java.util.Map;

/*
HashMap implements the Map interface covered in the previous topic, so it inherits put(), get(), remove(), containsKey(), and containsValue() exactly as described there. What HashMap adds is a specific internal storage strategy: an array of buckets, where each bucket can hold one or more key-value entries.

When an entry is added, Java calls hashCode() on the key, spreads that value across the array's length, and uses the result as the index of the bucket the entry belongs in.
Looking a key up with get() repeats the exact same computation: hash the key, jump straight to that one bucket, and only search inside it rather than scanning every entry in the map.


*/

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Double> prices = new HashMap<>();

        prices.put("apple", 0.5);
        prices.put("mango", 1.2);

        System.out.println(prices.get("apple")); // 0.5
        System.out.println(prices.size()); // 2
    }
}
