import java.util.HashMap;
import java.util.Map;

public class CoreMethod {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();

        stock.put("apples", 50);
        stock.put("bananas", 30);

        System.out.println(stock.containsKey("apples")); // true
        System.out.println(stock.containsValue(30)); // true
        System.out.println(stock.get("cherries")); // null, key absent

        stock.remove("bananas");
        System.out.println(stock.size()); // 1
    }
}
