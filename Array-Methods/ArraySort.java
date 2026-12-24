import java.util.*;

/*
Arrays.sort changes the original array directly. 
If you still need the unsorted order somewhere else, take a copy first with Arrays.copyOf or clone before sorting, 
both covered in the previous topics.
*/
class ArraySort {
    public static void main(String[] args) {
        int[] numbers = { 5, 2, 8, 1, 9 };

        int[] copy = Arrays.copyOf(numbers, numbers.length);

        System.out.println(Arrays.toString(copy));

        Arrays.sort(numbers); // changes in OG Array itself

        System.out.println(Arrays.toString(numbers)); // [1, 2, 5, 8, 9]
    }
}