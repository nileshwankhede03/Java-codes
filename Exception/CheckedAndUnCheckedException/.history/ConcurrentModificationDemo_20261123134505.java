import java.util.ArrayList;
import java.util.List;

public class ConcurrentModificationDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));

        try {
            
        } catch (java.util.ConcurrentModificationException e) {
            // TODO: handle exception
        }
    }
}
