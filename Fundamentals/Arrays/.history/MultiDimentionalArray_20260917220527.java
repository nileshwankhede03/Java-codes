
// Java मध्ये 2D array हा वेगळ्या प्रकारचा container नाही. तो प्रत्यक्षात एक array आहे ज्याच्या प्रत्येक element मध्ये दुसरा array असतो.

// Outer Array
//    |
//    ├── Row 0 → {10, 20, 30}
//    |
//    └── Row 1 → {40, 50, 60}

// Outer array मध्ये प्रत्येक row साठी एक reference असतो. प्रत्येक reference त्याच्या स्वतःच्या one-dimensional array कडे point करतो आणि त्या array मध्ये त्या row मधील actual values असतात.

// म्हणूनच Java मधील multi-dimensional arrays ला अनेकदा:

// Array of Arrays — म्हणजे arrays चा array

import java.util.Arrays;

public class MultiDimentionalArray {
    public static void main(String[] args) {
        int[][] arr = {
                { 10, 20, 30 },
                { 40, 50, 60 }
        };

        // System.out.println(arr[0]); // [I@2b2fa4f7
        // System.out.println(arr[1]); // I@2b2fa4f7

        System.out.println(Arrays.toString(arr[0])); // [10, 20, 30]
        System.out.println(Arrays.toString(arr[0])); // [10, 20, 30]

    }
}
