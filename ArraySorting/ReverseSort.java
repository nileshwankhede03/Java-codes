import java.util.*;

/*
*Comparator.reverseOrder() only works on object arrays. To sort a primitive array like int[] in descending order, either box it into an Integer[] first, or sort ascending and reverse it manually with a loop, as shown above.
 */
public class ReverseSort {
    public static void main(String[] args) {
        Integer[] numbers = { 5, 2, 8, 1, 9 };

        Arrays.sort(numbers, Comparator.reverseOrder());

        System.out.println(Arrays.toString(numbers)); // [9, 8, 5, 2, 1]

        int[] primitives = { 5, 2, 8, 1, 9 };
        // System.out.println(primitives.length - 1 - 0); // last should be dynamic to
        // get last index of an array
        // System.out.println(primitives[primitives.length - 1 - 0]);// actual element
        // is here!

        Arrays.sort(primitives); // ascending only, no comparator overload exists for int[]
        System.out.println(Arrays.toString(primitives));

        // for reverse will use swap logic

        for (int i = 0; i < primitives.length / 2; i++) {
            int temp = primitives[i];
            primitives[i] = primitives[primitives.length - 1 - i];
            primitives[primitives.length - 1 - i] = temp;
        }

        System.out.println("After rev sort : " + Arrays.toString(primitives));

    }
}
