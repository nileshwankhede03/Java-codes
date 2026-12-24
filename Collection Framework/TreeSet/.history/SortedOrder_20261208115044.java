import java.util.*;
/*

*/
public class SortedOrder {
    public static void main(String[] args) {
        Set<String> names = new TreeSet<>();

        names.add("Max");
        names.add("Ann");
        names.add("Zoe");
        System.out.println(names); // [Ann, Max, Zoe]

        names.remove("Max");
        names.add("Ivy");
        System.out.println(names); // [Ann, Ivy, Zoe], still sorted
    }
}
