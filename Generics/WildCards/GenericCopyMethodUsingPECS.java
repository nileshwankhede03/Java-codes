import java.util.ArrayList;
import java.util.List;

// PECS : Producer Extends, Consumer Super
//          Read                Write

public class GenericCopyMethodUsingPECS {
    public static <T> void copy(List<? super T> dest, List<? extends T> src) {
        for (T item : src) {
            dest.add(item);
        }
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(1, 2, 3); // src
        List<Number> numbers = new ArrayList<>(); // dest

        copy(numbers, ints); // dest is List<Number>, src is List<Integer>
        System.out.println(numbers); // [1, 2, 3]
    }
}
