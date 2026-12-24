import java.util.HashMap;
import java.util.Map;

public class KeysUniqueValueCanBeRepeated {
    public static void main(String[] args) {
        Map<String, String> capitals = new HashMap<>();

        String old1 = capitals.put("india", "Delhi"); // old1 is null, new entry
        String old2 = capitals.put("india", "New Delhi"); // old2 is "Delhi", overwritten

        System.out.println(capitals.size()); // 1, still one key
        System.out.println(capitals.get("india")); // New Delhi
    }
}
