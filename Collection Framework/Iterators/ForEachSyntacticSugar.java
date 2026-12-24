import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ForEachSyntacticSugar {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Amit", "Priya", "Rahul"));

        // what gets written
        for (String name : names) {
            System.out.println(name);
        }

        // what the compiler actually generates underneath
        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);
        }
    }
}
