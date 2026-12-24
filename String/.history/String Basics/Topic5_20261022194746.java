
// String Is Final: No Subclassing Allowed

public class Topic4 extends String {
    public static void main(String[] args) {

    }
}

/*
 * Topic4.java:2: error: cannot inherit from final String
 * public class Topic4 extends String {
 * ^
 * 1 error
 */

/*
 * public final class String {
 * // ... implementation ...
 * }
 * 
 * // class MyString extends String { }
 * // Compile time error: cannot inherit from final String
 */