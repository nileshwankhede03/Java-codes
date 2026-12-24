import java.util.Properties;

public class HashTableStillShowsUp {
    public static void main(String[] args) {

        // Properties extends Hashtable<Object, Object> directly, a leftover from Java's
        // earliest days
        Properties config = new Properties();
        config.setProperty("timeout", "30");
        System.out.println(config.getProperty("timeout")); // 30
        
    }
}
