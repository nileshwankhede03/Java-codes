import java.util.Map;
import java.util.TreeMap;

public class SortedByKeys {
    public static void main(String[] args) {
        Map<String, Integer> populations = new TreeMap<>();
        populations.put("mango", 3);
        populations.put("apple", 1);
        populations.put("banana", 2);

        System.out.println(populations);
        // {apple=1, banana=2, mango=3}, sorted alphabetically, not by insertion order
    }
}
