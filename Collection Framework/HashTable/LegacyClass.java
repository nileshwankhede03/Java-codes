import java.util.Hashtable;
import java.util.Map;

class LegacyClass {
    public static void main(String[] args) {
        Map<String, Integer> inventory = new Hashtable<>();

        inventory.put("apples", 50);
        inventory.put("bananas", 30);

        System.out.println(inventory.get("apples")); // 50
        System.out.println(inventory.size()); // 2
    }
}