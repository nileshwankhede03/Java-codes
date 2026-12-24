import java.util.HashSet;
import java.util.Set;

public class ConcurrentModificationExceptionTheFailFastMechanism {
    public static void main(String[] args) {
        Set<Integer> ids = new HashSet<>(Set.of(1, 2, 3, 4));

        for (int id : ids) {
            if (id == 2) {
                ids.remove(id); // throws ConcurrentModificationException
            }
        }
    }
}
