import java.util.ArrayList;
import java.util.List;

public class LowerBoundedWildcards {
    public static void addNumbers(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
        // Integer first = list.get(0); // does not compile, only Object is guaranteed
    }

    public static void main(String[] args) {
        List<Number> numbers = new ArrayList<>();
        addNumbers(numbers); // works, Number is a supertype of Integer

        List<Object> objects = new ArrayList<>();
        addNumbers(objects); // works too, Object is a supertype of Integer
    }
}
