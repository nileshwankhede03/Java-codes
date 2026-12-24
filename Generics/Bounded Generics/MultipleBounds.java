import java.io.Serializable;

public class MultipleBounds {
    public static <T extends Comparable<T> & Serializable> T maxSerializable(T a, T b) {
        T result = a.compareTo(b) > 0 ? a : b;
        return result; // safe to serialize too, Serializable is guaranteed by the bound
    }

    public static void main(String[] args) {
        Integer winner = maxSerializable(15, 42); // Integer satisfies both Comparable<Integer> and Serializable
        System.out.println(winner);
    }
}
