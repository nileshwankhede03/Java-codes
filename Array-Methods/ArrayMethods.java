//java.util.Arrays मधील सर्व 6 Methods ची Java Code Examples दिली आहेत.
/*

1. Arrays.toString()
Array मधील सर्व Elements वाचता येतील अशा स्वरूपात Print करते.

2. Arrays.fill()
Array मधील सर्व Elements एकाच Value ने Replace करते.

3. Arrays.equals()
दोन Arrays मधील Elements समान क्रमाने आहेत का, हे तपासते.

4. Arrays.copyOf()
मूळ Array मधून ठरावीक Length चा नवीन Array तयार करते.

5. Arrays.copyOfRange()
मूळ Array मधील ठरावीक Range मधील Elements कॉपी करून नवीन Array तयार करते.

6. Arrays.binarySearch()
आधीच Sorted असलेल्या Array मध्ये एखादा Element शोधून त्याचा Index Return करते.

Arrays.equals, Arrays.copyOf, Arrays.copyOfRange, and Arrays.binarySearch never change the array you pass in, they only read it. Arrays.fill is the one method in this list that deliberately mutates the array you give it.
*/

import java.util.*;

public class ArrayMethods {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };

        // 1. System.out.println(Arrays.toString(arr)); (No need of for loop)

        // 2. Arrays.fill(arr, 5);
        // System.out.println(Arrays.toString(arr)); // [5, 5, 5, 5, 5]

        // दोन Arrays मधील Elements equal आहेत का, हे तपासते.

        // int[] arr1 = { 10, 20, 30 };
        // int[] arr2 = { 10, 20, 30 };
        // int[] arr3 = { 10, 30, 20 };

        // System.out.println(Arrays.equals(arr1, arr2)); // true

        // System.out.println(Arrays.equals(arr2, arr3)); // false

        // 4. Arrays.copyOf()
        // मूळ Array मधून ठरावीक Length चा नवीन Array तयार करते.

        // int[] copy = Arrays.copyOf(arr, 10); // [10, 20, 30, 40, 50, 0, 0, 0, 0, 0]
        // System.out.println(Arrays.toString(copy));

        // 5. Arrays.copyOfRange()
        // मूळ Array मधील ठरावीक Range मधील Elements कॉपी करून नवीन Array तयार करते.

        // int[] copyofArrRange = Arrays.copyOfRange(arr, 1, 4);
        // System.out.println(Arrays.toString(copyofArrRange)); // [20, 30, 40]

        // 6. Arrays.binarySearch()
        // आधीच Sorted असलेल्या Array मध्ये एखादा Element शोधून त्याचा Index Return
        // करते.

        int index = Arrays.binarySearch(arr, 30);
        System.out.println(index); // 2

        int[][] grid = {
                { 10, 20 },
                { 30, 40 }
        };

        System.out.println(Arrays.toString(grid));
        System.out.println(Arrays.deepToString(grid));

        int[] numbers = new int[5];
        Arrays.fill(numbers, 7);
        System.out.println(Arrays.toString(numbers)); // [7, 7, 7, 7, 7]

        Arrays.fill(numbers, 1, 3, 0); // fill indices 1 and 2 only, index 3 is excluded
        System.out.println(Arrays.toString(numbers)); // [7, 0, 0, 7, 7]

        // Calling Arrays.fill(numbers, 0) with just two arguments overwrites every
        // single element, not just the first one. Reach for the four argument overload,
        // with explicit start and end indices, whenever you only mean to touch part of
        // the array.

        int[] a = { 1, 2, 3 };
        int[] b = { 1, 2, 3 };

        System.out.println(a == b); // false, two different array objects
        System.out.println(Arrays.equals(a, b)); // true, identical contents

        int[][] g1 = {
                { 10, 20 },
                { 30, 40 }
        };

        int[][] g2 = {
                { 10, 20 },
                { 30, 40 }
        };

        System.out.println(Arrays.equals(g1, g2));
        System.out.println(Arrays.deepEquals(g1, g2));

        // Arrays.equals(g1, g2) — दोन्ही बाहेरील Arrays मधील Row References वेगवेगळे
        // असल्यामुळे false Return करते.

        // Arrays.deepEquals(g1, g2) — प्रत्येक Row मधील Values तपासते. सर्व Values समान
        // असल्यामुळे true Return करते.

        int[] original = { 1, 2, 3, 4, 5 };

        int[] grown = Arrays.copyOf(original, 8);
        System.out.println(Arrays.toString(grown)); // [1, 2, 3, 4, 5, 0, 0, 0]

        int[] shrunk = Arrays.copyOf(original, 3);
        System.out.println(Arrays.toString(shrunk)); // [1, 2, 3]

        int[] slice = Arrays.copyOfRange(original, 1, 4);
        System.out.println(Arrays.toString(slice)); // [2, 3, 4], index 4 is excluded

        
    }
}
