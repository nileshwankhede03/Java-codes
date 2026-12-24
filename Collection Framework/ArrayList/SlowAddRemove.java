import java.util.ArrayList;
import java.util.List;

public class SlowAddRemove {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Sam");
        names.add("Max");
        names.add("Ivy");

        names.add(1, "Zoe"); // insert at index 1
        System.out.println(names); // [Sam, Zoe, Max, Ivy]
        // Max and Ivy both shifted one position to the right to make room.

        names.remove(0); // remove from the front
        System.out.println(names); // [Zoe, Max, Ivy]
        // Every remaining element shifted one position to the left.
    }
}
