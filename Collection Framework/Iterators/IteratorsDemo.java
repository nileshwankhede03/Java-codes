import java.util.*;

public class IteratorsDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Amit", "Priya", "Rahul"));

        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);
        }
    }
}

// Amit
// Priya
// Rahul