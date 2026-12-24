// length() — String मधील Characters ची संख्या देते.
// charAt(0) — Index 0 वरील Character देते.
// substring(1) — Index 1 पासून शेवटपर्यंतचा भाग देते.

public class Demo1 {
    public static void main(String[] args) {
        String name = "Nilesh";
        System.out.println(name);

        int x = 5;
        // x.something(); // compile error, primitives have no methods

        String s = "hi";
        int len = s.length(); // valid, String is a class with real methods
        System.out.println(len); // 2

        System.out.println(name.length());
        System.out.println(name.charAt(0));
        System.out.println(name.substring(1));
    }
}
