import java.util.*;
// The order is source array, source start index, destination array, destination start index, then number of elements to copy. Swapping any two of these compiles perfectly fine and silently copies the wrong data instead of raising an error.

// System.arraycopy() — सर्वात Flexible आणि Fast Copying Option
// Java मध्ये System.arraycopy() ही Array Copy करण्यासाठी वापरली जाणारी एक Low-level Method आहे.

// clone() आणि Arrays.copyOf() या Methods नवीन Array तयार करून Copy करतात. पण System.arraycopy() मध्ये तुम्ही एका Source Array मधील ठरावीक Elements आधीपासून अस्तित्वात असलेल्या Destination Array मध्ये Copy करू शकता.

// यामध्ये तुम्ही ठरवू शकता:
// - Source Array: कोणत्या Array मधून Copy करायचे.
// - Source Position: कोणत्या Index पासून Copy करायचे.
// - Destination Array: कोणत्या Array मध्ये Copy करायचे.
// - Destination Position: कोणत्या Index पासून Paste करायचे.
// - Length: किती Elements Copy करायचे.

public class arrayCopyMethod {
    public static void main(String[] args) {
        // System.arraycopy(
        // source, // Source Array
        // sourcePos, // Copy कुठून सुरू करायचे
        // destination, // Destination Array
        // destPos, // Paste कुठे सुरू करायचे
        // length // किती Elements Copy करायचे
        // );

        int[] source = { 1, 2, 3, 4, 5 };
        int[] destination = new int[source.length];

        System.arraycopy(source, 0, destination, 0, source.length);

        System.out.println(Arrays.toString(destination)); // [1, 2, 3, 4, 5]

        // Copy just a middle slice into an existing array, at a specific offset
        int[] merged = new int[10];

        System.arraycopy(source, 1, merged, 3, 3);
        System.out.println(Arrays.toString(merged)); // [0, 0, 0, 2, 3, 4, 0, 0, 0, 0]

    }
}
