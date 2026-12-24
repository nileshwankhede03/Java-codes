import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CollectionVsCollections {
    public static void main(String[] args) {
        // Collection is an Interface
        Collection<Integer> numbers = new ArrayList<>();

        // Collections is a Utility Class
        Collections.sort(new ArrayList<Integer>());
    }
}