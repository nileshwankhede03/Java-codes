import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class WhenInsertionOrderMatters {
    public static void main(String[] args) {
        List<String> rawVisits = List.of("home", "cart", "home", "checkout", "cart");
        Set<String> uniqueInOrder = new LinkedHashSet<>(rawVisits);

        System.out.println(uniqueInOrder); // [home, cart, checkout]

    }
}
