import java.util.ArrayList;
import java.util.List;

public class IndexBasedAccess {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Carol");

        // E get(int var1);

        String element = names.get(865);
        System.out.println(element);

        // E set(int var1, E var2);
        names.set(1, "Nilu");

        // int indexOf(Object var1);
        System.out.println(names.indexOf("Nilu")); // 1

        System.out.println(names);
    }
}
// लक्षात ठेवा: get(index) वापरण्यापूर्वी तो Index Valid आहे की नाही, हे तपासा.
// त्यामुळे IndexOutOfBoundsException टाळता येतो.