import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> stock = new LinkedHashMap<>();

        stock.put("mango", 30);
        stock.put("apple", 50);
        stock.put("kiwi", 15);

        System.out.println(stock);
        // {mango=30, apple=50, kiwi=15}, always in this order
    }
}
