import java.util.ArrayList;
import java.util.List;

// List = Insertion Order Maintained + Duplicate Elements Allowed.
public class ListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Red");
        list.add("Green");

        System.out.println(list);
    }
}