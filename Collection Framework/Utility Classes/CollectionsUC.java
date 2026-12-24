import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionsUC {
    public static void main(String[] args) {
        List<Integer> scores = new ArrayList<>(Arrays.asList(72, 95, 60, 88));

        System.out.println(Collections.max(scores)); // 95

        // scores.add(143); // we can do it

        Collections.sort(scores);
        System.out.println(scores); // [60, 72, 88, 95]
    }
}
