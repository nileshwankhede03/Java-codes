import java.util.Arrays;

public class GenericSwap {
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {

        String[] names = { "Amit", "Priya", "Rahul" };
        swap(names, 0, 2);
        System.out.println(Arrays.toString(names)); // [Rahul, Priya, Amit]

        Integer[] scores = { 72, 85, 91 };
        swap(scores, 0, 1);
        System.out.println(Arrays.toString(scores)); // [85, 72, 91]
    }
}
