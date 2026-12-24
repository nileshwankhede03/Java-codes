import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Iterator म्हणजे Collection मधील elements एक-एक करून traverse/वाचण्यासाठी वापरला जाणारा object.

public class IteratorDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("Nilesh");
        names.add("Rahul");
        names.add("Amit");

        Iterator<String> iterator = names.iterator();

        System.out.println(iterator.toString());

        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }
    }
}
