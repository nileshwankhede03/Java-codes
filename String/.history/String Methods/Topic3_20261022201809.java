
public class Topic2 {
    public static void main(String[] args) {
        String word = "hello";

        System.out.println(word.substring(2)); // llo
        System.out.println(word.substring(2, 4)); // ll
        // Passing the same value for both indexes returns "" rather than throwing,
        // which is a handy building block when a computed length happens to be zero.
        System.out.println(word.substring(0, 0)); // an empty string, a valid, non-error result

    }
}