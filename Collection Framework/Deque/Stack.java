import java.util.ArrayDeque;
import java.util.Deque;

public class Stack {
    public static void main(String[] args) {
        Deque<String> undoHistory = new ArrayDeque<>();
        undoHistory.push("Typed Hello");
        undoHistory.push("Typed World");
        undoHistory.push("Deleted a word");

        System.out.println(undoHistory.pop()); // Deleted a word, most recent action undoes first
    }
}