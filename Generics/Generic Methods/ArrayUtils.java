/*
*Generic methods are overwhelmingly written as static methods on plain utility classes, exactly like first above. Instance methods can be generic too, but reaching for a static generic method is the far more common pattern for a piece of logic that does not depend on any object's internal state.
*/

public class ArrayUtils {
    // ArrayUtils itself is not a generic class
    public static <T> T first(T[] array) {
        return array[0];
    }

    public static void main(String[] args) {
        String[] names = { "Amit", "Priya", "Rahul" };
        Integer[] scores = { 72, 85, 91 };

        String firstName = ArrayUtils.first(names); // T resolved to String for this call
        Integer firstScore = ArrayUtils.first(scores); // T resolved to Integer for this call

        System.out.println(firstName);
        System.out.println(firstScore);
    }
}
