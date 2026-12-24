import java.util.ArrayList;
import java.util.List;

public class SimpleStack<T> {
    private final List<T> elements = new ArrayList<>();

    public void push(T item) {
        elements.add(item);
    }

    public T pop() {
        if (elements.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return elements.remove(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public static void main(String[] args) {
        SimpleStack<String> stack = new SimpleStack<>();

        stack.push("first");
        stack.push("second");

        System.out.println(stack.pop()); // second
        System.out.println(stack.pop()); // first
        System.out.println(stack.pop()); // IllegalStateException: Stack is empty
    }
}
