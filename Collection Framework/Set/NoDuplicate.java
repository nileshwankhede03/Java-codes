import java.util.HashSet;
import java.util.Set;

public class NoDuplicate {
    public static void main(String[] args) {
        Set<String> visited = new HashSet<>();

        boolean firstAdd = visited.add("home.html");
        boolean secondAdd = visited.add("home.html");

        System.out.println(firstAdd); // true, newly added
        System.out.println(secondAdd); // false, already present
        System.out.println(visited.size()); // 1, the duplicate was ignored
    }
}
