import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditor {
    Deque<String> undoHistory = new ArrayDeque<>(); // used as a Stack
    Deque<String> saveQueue = new ArrayDeque<>(); // used as a Queue

    

    public static void main(String[] args) {

    }
}
