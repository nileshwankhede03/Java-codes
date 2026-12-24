// length() — String मधील Characters ची संख्या देते.
// charAt(0) — Index 0 वरील Character देते.
// substring(1) — Index 1 पासून शेवटपर्यंतचा भाग देते.

// Because String is a reference type, an uninitialized String field defaults to null, and calling any method on a null String throws a NullPointerException. An uninitialized int field defaults to 0 and can never be null. This single difference explains a large share of early NullPointerException bugs.

public class Topic1 {
    public static void main(String[] args) {
        String name = "Nilesh";
        System.out.println(name);

        System.out.println(name.length());
        System.out.println(name.charAt(0));
        System.out.println(name.substring(1));

        int x = 5;
        // x.something(); // compile error, primitives have no methods

        String s = "hi";
        int len = s.length(); // valid, String is a class with real methods
        System.out.println(len); // 2
    }
}
