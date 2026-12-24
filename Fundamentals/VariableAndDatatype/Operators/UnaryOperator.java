
/**
 * UnaryOperator
 * + : Ye generally kuch special nahi karta.
 * - : Ye sign reverse karta hai.
 * ++
 * --
 */
public class UnaryOperator {
    public static void main(String[] args) {
        int x = 5;
        int y = -5;

        // System.out.println(+y); // -5
        // System.out.println(-x); // -5
        // System.out.println(-y); // 5

        // int value = 5;
        // value++; // value = value + 1
        // System.out.println(value);

        // ++x → Pre-increment (read leeft to right ) ex : 1) ++ 2) x
        // x++ → Post-increment (read leeft to right )
        System.out.println(x);
        int ans = x++ + 5;
        System.out.println(ans); // 10
        System.out.println(x); // 6

    }
}