import java.util.*;

// जेव्हा तुम्हाला मूळ Array सारख्याच Size ची Copy तयार करायची असेल, तेव्हा clone() वापरा. ही सोपी पद्धत आहे.
// पण जेव्हा नवीन Array ची Length मूळ Array पेक्षा वेगळी हवी असेल, तेव्हा Arrays.copyOf() किंवा Arrays.copyOfRange() वापरा.

public class CopyOfAndRange {
    public static void main(String[] args) {
        int[] original = { 1, 2, 3 };

        int[] exactCopy = Arrays.copyOf(original, original.length); // an exact-size independent copy

        // int[] limitedCopy = Arrays.copyOfRange(original, 1, 2);
        // for (int i : limitedCopy) {
        // System.out.println(i);
        // }
        exactCopy[0] = 99;
        System.out.println(original[0]); // 1, unaffected

        System.out.println(original);
        System.out.println(exactCopy);

        System.out.println(original == exactCopy);
        System.out.println(Arrays.equals(original, exactCopy));
    }
}
