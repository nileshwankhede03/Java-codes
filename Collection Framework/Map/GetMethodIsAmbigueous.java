import java.util.HashMap;
import java.util.Map;

public class GetMethodIsAmbigueous {
    public static void main(String[] args) {
        Map<String, String> users = new HashMap<>();

        users.put("Nilesh", "Developer");
        users.put("Rahim", null);

        // Case 1: Key does not exist
        System.out.println(users.get("sanjana")); // null , key is absent

        // Case 2: Key exists, but value is null
        System.out.println(users.get("Rahim")); // null , because actual value is null

        // Check whether key exists (Preferred for checking keys)

        System.out.println(users.containsKey("Nilesh")); // true
        System.out.println(users.containsKey("sanjana")); // false

        // Get value with a default value if key is missing
        // Using getOrDefault()
        System.out.println(users.getOrDefault("Sneha", "not found")); // not found
    }
}
