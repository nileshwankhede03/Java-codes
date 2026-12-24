import java.util.LinkedHashMap;
import java.util.Map;

public class AccessOrderMode {
    public static void main(String[] args) {
        Map<String, Integer> m = new LinkedHashMap<>(16, 0.75f, true); // accessOrder = true

        m.put("a", 1);
        m.put("b", 2);
        m.put("c", 3);

        m.get("b"); // touching b moves it to the end

        System.out.println(m);
        // {a=1, c=3, b=2}, b is now the most recently used entry
    }
}
