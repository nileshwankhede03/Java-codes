import java.util.HashMap;
import java.util.Map;

public class MapMethods {
    public static void main(String[] args) {
        Map<String, Integer> ages = new HashMap<>();

        ages.put("Nilesh", 23);
        ages.put("Sanjana", 24);
        ages.put("Kalyani", 28);

        System.out.println(ages.put("Kalyani", 29)); // returns old value

        // we can access any value by prividing its key using get() method & ans nasel
        // trr null
        // System.out.println(ages.get("Nilesh"));
        // System.out.println(ages.get("Nilu"));

        // Map itself cannot be looped directly, iterate one of its views instead:
        for (String key : ages.keySet()) {
            System.out.println(key + " is " + ages.get(key));
        }

        // getKey() , getValue() is a method
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
