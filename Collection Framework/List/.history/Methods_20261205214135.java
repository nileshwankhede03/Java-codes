import java.util.ArrayList;
import java.util.List;

public class Methods {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();

        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Mango");

        // add , remove , contains , get(index) , size , isEmpty

        System.out.println("Size of fruits: " + fruits.size()); // 3
        System.out.println(fruits.contains("Mango")); // true
        fruits.remove("Mango"); // removes only the first Mango

        System.out.println(fruits); // [Apple, Mango]

        System.out.println(fruits.get(1)); // Mango

        fruits.clear(); // clear the list

        System.out.println(fruits.isEmpty()); // true

    }
}
