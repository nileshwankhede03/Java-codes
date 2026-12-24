import java.util.HashMap;
import java.util.Map;

public class NoOrdering {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("zebra", 10);
        scores.put("apple", 20);
        scores.put("mango", 30);

        System.out.println(scores);
        // Output order is unspecified, commonly something like
        // {mango=30, apple=20, zebra=10} rather than insertion order.
    }
}
