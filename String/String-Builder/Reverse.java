
public class Reverse {
    static String reverseAnyString(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    public static void main(String[] args) {
        String original = "Hello";

        String reversed = new StringBuilder(original).reverse().toString();

        System.out.println(reversed); // olleH

        // StringBuilder cha result ha final nasto so toString() ne ghya final result

        String name = "nilesh";
        String ultanavv = new StringBuilder(name).reverse().toString();
        System.out.println(ultanavv);

        System.out.println(reverseAnyString("data"));

    }
}
