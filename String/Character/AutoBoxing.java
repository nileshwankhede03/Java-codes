
import java.util.*;

public class AutoBoxing {
    public static void main(String[] args) {
        char c = 'A'; // a plain primitive, no object involved
        Character boxed = c; // autoboxed into a Character object automatically

        List<Character> letters = new ArrayList<>();
        letters.add('x'); // autoboxed on the way in
        char first = letters.get(0); // unboxed back to a plain char automatically

        System.out.println(first);

    }
}
