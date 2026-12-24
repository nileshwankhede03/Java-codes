import java.util.*;

public class IterateMap {
    public static void main(String[] args) {
        Map<String, Integer> scores = new LinkedHashMap<>();
        scores.put("Amit", 90);
        scores.put("Priya", 85);
        scores.put("Rahul", 78);

        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("Key : " + entry.getKey() + " " + " value : " + entry.getValue());
        }
    }
}
