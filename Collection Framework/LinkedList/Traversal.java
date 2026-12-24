import java.util.LinkedList;

public class Traversal {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();

        for (int i = 0; i < 5; i++) {
            names.add("Item" + i);
        }

        // Slow: get(i) inside a loop walks the chain from an end on every single call.
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }

        // Fast: a for-each loop uses an iterator that walks the chain exactly once.
        for (String item : names) {
            System.out.println(item);
        }

    }
}
