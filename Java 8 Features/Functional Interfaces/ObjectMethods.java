import java.util.Comparator;
import java.util.List;

/*
Interface मध्ये फक्त Abstract Method असतो असे नाही. त्यामध्ये इतर प्रकारचे Methods देखील असू शकतात.

उदाहरणार्थ:
- Default Methods
- Static Methods
- Private Methods
- Object Class मधील Public Methods
हे Methods Functional Interface मधील एक Abstract Method मोजताना Count केले जात नाहीत.
*/
public class ObjectMethods {
    // Comparator declares compare and equals; only compare is abstract for this
    // purpose,
    // because equals is already a public method of Object
    @FunctionalInterface
    interface Ranker extends Comparator<String> {

        @Override
        boolean equals(Object obj); // redeclared, still does not count
    }

    public static void main(String[] args) {
        Ranker byLength = (a, b) -> Integer.compare(a.length(), b.length());

        List<String> queues = new java.util.ArrayList<>(List.of("shipping", "billing", "ops"));

        queues.sort(byLength);
        System.out.println(queues);

        // the lambda inherited Object's equals, it did not implement the redeclared one
        System.out.println("equals itself: " + byLength.equals(byLength));
    }
}
