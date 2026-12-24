import java.util.Map;

public class PairX {
    public static void main(String[] args) {
        Map<String, Integer> scores = Map.of("Amit", 91, "Priya", 85);
        // System.out.println(scores);
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + " scored " + entry.getValue());
        }
    }
}