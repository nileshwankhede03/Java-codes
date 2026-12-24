import java.util.Set;

public class ForEachSet {
    public static void main(String[] args) {
        Set<String> cities = Set.of("Pune", "Pune", "Mumbai", "Nashik");

        for (String city : cities) {
            System.out.println(city);
        }
    }
}
