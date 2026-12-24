import java.util.Objects;

public class ObjectsUC {
    public static void main(String[] args) {
        String a = "hello";
        String b = null;

        boolean res = Objects.equals(a, b); // false, no NullPointerException
        System.out.println(res);

        boolean ans = Objects.equals(null, null); // true, both null counts as equal
        System.out.println(ans);

        System.out.println(Objects.hashCode(b)); // 0, safe on a null reference

        System.out.println(Objects.isNull(null)); // true

        System.out.println(Objects.toString(b));

        System.out.println(Objects.hash(a));

        System.out.println(Objects.hashCode(a));
    }
}
