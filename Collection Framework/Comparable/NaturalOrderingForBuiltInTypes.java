import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NaturalOrderingForBuiltInTypes {
    public static void main(String[] args) {
        // प्रत्येक Uppercase Letter हा Lowercase Letter च्या आधी sort होतो. means priority Uppercase la aahe

        List<Integer> numbers = new ArrayList<>(List.of(30, 5, 100, 1));
        Collections.sort(numbers);
        System.out.println(numbers); // [1, 5, 30, 100], numeric order

        List<String> words = new ArrayList<>(List.of("banana", "Apple", "cherry"));
        Collections.sort(words);
        System.out.println(words); // [Apple, banana, cherry], uppercase A sorts before lowercase b

    }
}
