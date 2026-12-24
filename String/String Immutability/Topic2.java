
public class Topic2 {
    public static void main(String[] args) {
        String s = "hello";
        String result = s.concat(" world");

        System.out.println(s); // hello, completely unchanged
        System.out.println(result); // hello world, a brand new, separate object
        System.out.println(s == result); // false, two different objects entirely
    }
}