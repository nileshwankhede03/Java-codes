import java.util.ArrayList;
import java.util.List;

public class TheWildCardProblem {
    public static void main(String[] args) {
        String[] stringArray = new String[3];
        Object[] objectArray = stringArray; // legal, arrays are covariant

        objectArray[0] = 42; // compiles, but throws ArrayStoreException at runtime
        // System.out.println(objectArray);

        List<String> names = new ArrayList<>();
        List<Object> objects = names; // does not compile at all, generics are invariant
    }
}
