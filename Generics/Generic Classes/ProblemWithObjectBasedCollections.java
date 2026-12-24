import java.util.ArrayList;
import java.util.List;

public class ProblemWithObjectBasedCollections {
    public static void main(String[] args) {
        List names = new ArrayList(); // raw type, no type parameter at all

        names.add("Nilesh");
        names.add(7358);

        String name = (String) names.get(0);
        int number = (int) names.get(1);

        String first = (String) names.get(0); // works, index 0 really is a String
        String second = (String) names.get(1); // compiles, but throws ClassCastException at runtime

        System.out.println(first);
        System.out.println(second);
    }
}
