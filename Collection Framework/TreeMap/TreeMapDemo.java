import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {
        Map<Integer, String> scores = new TreeMap<>();
        scores.put(50, "banana");
        scores.put(20, "apple");
        scores.put(80, "mango");

        System.out.println(scores); // {20=apple, 50=banana, 80=mango}
        System.out.println(scores.get(20)); // apple
        System.out.println(scores.size()); // 3
    }
}