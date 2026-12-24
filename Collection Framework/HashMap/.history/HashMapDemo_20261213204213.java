import java.util.HashMap;
import java.util.Map;


public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Double> prices = new HashMap<>();

        prices.put("apple", 0.5);
        prices.put("mango", 1.2);

        System.out.println(prices.get("apple")); // 0.5
        System.out.println(prices.size()); // 2
    }
}
