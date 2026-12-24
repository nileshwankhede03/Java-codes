import java.util.Set;
import java.util.TreeSet;

public class Demo {
    public static void main(String[] args) {
        Set<Integer> scores = new TreeSet<>();

        scores.add(42);
        scores.add(7);
        scores.add(19);

        System.out.println(scores); // [7, 19, 42], sorted automatically
    }
}
