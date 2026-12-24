import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShufflingAndMinMax {
    public static void main(String[] args) {
        List<Integer> scores = new ArrayList<>(List.of(72, 95, 60, 88));

        System.out.println(Collections.max(scores)); // 95
        System.out.println(Collections.min(scores)); // 60

        Collections.shuffle(scores);
        System.out.println(scores); // [95, 88, 72, 60]
    }
}
