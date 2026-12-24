
/**
 * Topic5
 */
public class Topic5 {
    public static void main(String[] args) {
        String a = "cat";
        String b = "cat";

        System.out.println(a == b); // true, but only because both literals share one pooled object
    }
}