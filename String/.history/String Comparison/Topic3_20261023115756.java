// .equals(): Comparing Actual Content

public class Topic2 {
    public static void main(String[] args) {
        String a = "cat";
        String b = new String("cat");

        System.out.println(a.equals(b)); // true, same characters, object identity is irrelevant here
        System.out.println(a.equals("Cat")); // false, equals() is case sensitive
    }
}