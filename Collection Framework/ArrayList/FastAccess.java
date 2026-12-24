import java.util.ArrayList;
import java.util.List;

public class FastAccess {
    public static void main(String[] args) {
        List<String> scores = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            scores.add("Player " + i);
        }

        // get() costs the same whether reading index 0 or index 99999,
        // because it is a direct array index calculation, not a search.
        System.out.println(scores.get(0));
        System.out.println(scores.get(99999));

    }
}
