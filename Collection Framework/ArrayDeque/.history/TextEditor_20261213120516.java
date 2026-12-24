import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditor {
    private final Deque<String> undoHistory = new ArrayDeque<>(); // used as a Stack
    private final Deque<String> saveQueue = new ArrayDeque<>(); // used as a Queue

    void type(String action) {
        undoHistory.push(action);
        saveQueue.offer(action);
    }

    void undo() {
        if (!(undoHistory.isEmpty())) {
            System.out.println("Undoing: " + undoHistory.pop());
        }
    }

    void autosaveNext() {
        if (!(saveQueue.isEmpty())) {
            System.out.println("Saving: " + saveQueue.poll());
        }
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.type("Typed hello");
        editor.type("Typed world");
        editor.type("Deleted a word");

        editor.undo();  // Saving: Typed hello, oldest unsaved action first
        editor.autosaveNext();  // Saving: Typed hello, oldest unsaved action first
    }
}
