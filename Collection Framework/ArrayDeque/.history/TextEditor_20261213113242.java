import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditor {
    private final Deque<String> undoHistory = new ArrayDeque<>(); // used as a Stack
     final private Deque<String> saveQueue = new ArrayDeque<>(); // used as a Queue



    public static void main(String[] args) {

    }
}
