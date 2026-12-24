import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditor {
    private final Deque<String> undoHistory = new ArrayDeque<>(); // used as a Stack
    private final Deque<String> saveQueue = new ArrayDeque<>(); // used as a Queue

    void type(String action) {
        System.out.println(action);
        
        System.out.println(undoHistory.isEmpty()); // true


    }

    void undo() {
    }

    void autosaveNext() {
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.type("Typed hello");
        // editor.type("Typed world");
        // editor.type("Deleted a word");
    }
}
