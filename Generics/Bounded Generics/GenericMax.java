public class GenericMax {

    public static <T extends Comparable<T>> T max(T a, T b) {

        return a.compareTo(b) > 0 ? a : b;

    }

    public static void main(String[] args) {

        System.out.println(max(15, 42));

        System.out.println(max("banana", "apple"));

    }
}