import java.util.HashMap;
import java.util.Map;

public class NullKeysAndValue {
    public static void main(String[] args) {
        Map<String, String> sessions = new HashMap<>();

        sessions.put(null, "anonymous-session"); // one null key, allowed
        sessions.put("user42", null); // null value, allowed
        sessions.put("user43", null); // another null value, also allowed

        System.out.println(sessions.get(null)); // anonymous-session
        System.out.println(sessions.containsKey("user42"));  // true, even though its value is null
    }
}
