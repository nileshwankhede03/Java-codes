import java.util.ArrayList;
import java.util.List;

public class RemoveDuringForEach {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Amit", "Priya", "Rahul"));

        for (String name : names) {
            if (name.equals("Priya")) {
                names.remove(name); // throws ConcurrentModificationException
            }
        }
    }
}
