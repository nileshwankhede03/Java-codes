import java.util.ArrayList;
import java.util.List;

public class ConcurrentModificationDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));

        try {
            for (String name : names) {
                if (name.equals("Bob")) {
                    names.remove(name); // modifying the list while iterating it directly
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("Cannot modify a list while iterating over it directly");
        }
    }
}
