
public class Topic1 {
    public static void main(String[] args) {
        String s = "hello";
        System.out.println(s.length()); // 5
        System.out.println(s.charAt(0)); // h
        // There is no method on String that can change this specific object's
        // characters,
        // not append, not replace, not anything, ever, for as long as this object
        // exists

        String name = "Nilesh";
        name = name.concat(" Wankhede");
        String res = name.concat(" Wankhede");

        System.out.println(name);
        System.out.println(res);
    }
}
