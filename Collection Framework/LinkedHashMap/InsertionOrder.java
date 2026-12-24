import java.util.LinkedHashMap;
import java.util.Map;

public class InsertionOrder {
    public static void main(String[] args) {
        Map<String, Integer> visits = new LinkedHashMap<>();

        visits.put("home", 1);
        visits.put("about", 1);
        visits.put("home", 2); // updates existing key, does not move it

        System.out.println(visits);
        // {home=2, about=1}, home stays first, only its value changed
    }
}
