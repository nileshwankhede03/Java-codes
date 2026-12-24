import java.util.Hashtable;
import java.util.Map;

public class NoNullAtAll {
    public static void main(String[] args) {
        Map<String, String> sessions = new Hashtable<>();

        try {
            sessions.put(null, "anonymous"); // throws immediately
        } catch (NullPointerException e) {
            System.out.println("Hashtable rejected the null key");
        }

        try {
            sessions.put("user1", null); // also throws
        } catch (NullPointerException e) {
            System.out.println("Hashtable rejected the null value");
        }
    }
}
