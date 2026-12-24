import java.util.ArrayDeque;
import java.util.Deque;

public class BalancedParentheses {
    public static void main(String[] args) {
        System.out.println(isBalanced("(a + [b - c])")); // true
        System.out.println(isBalanced("(a + [b)")); // false
    }

    static boolean isBalanced(String expression) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == ']') {
                if (stack.isEmpty()) // chk for stack is not empty na
                    return false;

                char open = stack.pop();
                if ((c == ')' && open != '(') || (c == ']' && open != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
