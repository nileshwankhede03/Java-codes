import java.util.HashMap;
import java.util.Map;

public class NullKeysAndValue {
    public static void main(String[] args) {
        Map<String, String> sessions = new HashMap<>();

        sessions.put(null, "null");  // one null key, allowed
    }
}
