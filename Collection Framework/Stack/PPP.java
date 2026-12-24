import java.util.Stack;

public class PPP {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Plate 1");
        stack.push("Plate 2");
        stack.push("Plate 3");

        System.out.println(stack); // [Plate 1, Plate 2, Plate 3]
        System.out.println(stack.peek()); // Plate 3, still on the stack
        stack.pop(); // Plate 3, removed and returned
        stack.pop(); // Plate 2, removed and returned
        stack.pop(); // Plate 1, removed and returned

        System.out.println(stack); // []

        System.out.println(stack.isEmpty()); // true

    }
}
