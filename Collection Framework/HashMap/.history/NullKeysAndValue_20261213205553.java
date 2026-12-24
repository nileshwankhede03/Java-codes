import java.util.HashMap;
import java.util.Map;

public class NullKeysAndValue {
    public static void main(String[] args) {
        Map<String, String> sessions = new HashMap<>();

        sessions.put(null, "anonymous-session"); // one null key, allowed
        sessions.put("user42", null); // null value, allowed
        sessions.put("user43", null); // another null value, also allowed

        System.out.println(sessions.get(null)); // anonymous-session
        System.out.println(sessions.containsKey("user42")); // true, even though its value is null
    }
}

/*
 * Just as the Map topic pointed out, get() returning null does not distinguish
 * between an absent key and a key whose stored value genuinely is null. That
 * ambiguity is sharper on HashMap specifically, since null values are
 * explicitly supported rather than being an edge case. containsKey() or
 * getOrDefault() resolve it cleanly.
 */
