import java.util.LinkedHashSet;
import java.util.Set;

public class BrowsingHistory {
    public static void main(String[] args) {
        Set<String> history = new LinkedHashSet<>();

        history.add("home.html");
        history.add("cart.html");
        history.add("home.html"); // revisit, ignored, position unchanged
        history.add("checkout.html");

        for (String page : history) {
            System.out.println("Visited: " + page);
        }
        // Visited: home.html
        // Visited: cart.html
        // Visited: checkout.html
    }
}
