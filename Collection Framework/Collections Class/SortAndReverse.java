import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortAndReverse {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>(List.of("mango", "apple", "banana"));

        Collections.sort(fruits);
        System.out.println(fruits); // [apple, banana, mango]

        Collections.reverse(fruits);
        System.out.println(fruits); // [mango, banana, apple]
    }
}
