import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<String> mutable = new ArrayList<>(List.of("red", "green", "blue"));

        List<String> readOnly = Collections.unmodifiableList(mutable);

        mutable.add("yellow");

        System.out.println(readOnly.size()); // 4

    }
}
