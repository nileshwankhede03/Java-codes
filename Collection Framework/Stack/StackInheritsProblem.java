import java.util.Stack;

public class StackInheritsProblem {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);

        stack.add(0, 99); // legal! Stack is a Vector is a List, this compiles fine.
        System.out.println(stack); // [99, 1, 2], LIFO order is now broken
        System.out.println(stack.pop()); // 2, not 99, callers relying on push and pop alone are misled
    }
}
