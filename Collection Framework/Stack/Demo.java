
// Stack extends Vector implements List
import java.util.*;

public class Demo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Plate 1");
        stack.push("Plate 2");
        stack.push("Plate 3");

        System.out.println(stack); // [Plate 1, Plate 2, Plate 3]

        System.out.println(stack.peek());
    }
}