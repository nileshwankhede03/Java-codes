import java.util.LinkedList;

public class FastInsertionAndDeletion {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        names.add("Sam");
        names.add("Max");

        names.addFirst("Zoe"); // O(1), no shifting, just relinks the head pointer
        names.addLast("Tia"); // O(1), no shifting, just relinks the tail pointer

        System.out.println(names); // [Zoe, Sam, Max, Tia]

        String ans = names.removeFirst(); // O(1)
        System.out.println(ans); // Zoe

        String ans2 = names.removeLast(); // O(1)
        System.out.println(ans2); // Tia

        System.out.println(names); // [Sam, Max]
    }
}
