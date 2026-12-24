import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        Map<String, String> capitals = new HashMap<>();
        capitals.put("usa", "Washington DC");
        capitals.put("india", "New Delhi");
        capitals.put("japan", "Tokyo");

        System.out.println(capitals);
    }
}
