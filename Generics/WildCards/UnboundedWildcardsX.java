import java.util.ArrayList;
import java.util.List;

public class UnboundedWildcardsX {
    public static void printSize(List<?> list) {
        System.out.println("Size: " + list.size());
    }

    public static void main(String[] args) {
        // called with completely different element types, both are accepted
        printSize(new ArrayList<String>());
        printSize(new ArrayList<Integer>());
    }
}
