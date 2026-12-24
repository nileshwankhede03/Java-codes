import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PageVisitCounter {
    public static void main(String[] args) {
        List<String> log = List.of("/home", "/about", "/home", "/pricing", "/home", "/about");
        Map<String, Integer> visits = new HashMap<>();

        for (String page : log) {
            int current = visits.getOrDefault(page, 0);
            visits.put(page, current + 1);
        }

        for (Map.Entry<String, Integer> entry : visits.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " visits");
        }

        // /home: 3 visits, /about: 2 visits, /pricing: 1 visits (order not guaranteed)

    }
}
