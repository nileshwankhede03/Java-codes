// Every numeric primitive has a fixed range.
// If a value goes beyond the maximum or below the minimum, Java does not throw an error.
// It wraps around to the opposite end of the range.
// This behavior is called overflow.
// Overflow can create hard-to-find (subtle) bugs, especially in calculations and counters.

public class Overflow {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE; // 2147483647
        System.out.println(max);

        max++; // It wraps around to the opposite end of the range.
        System.out.println(max); // -2147483648

        byte max2 = 127;
        byte wrapped = (byte) (max2 + 1);
        System.out.println(wrapped); // -128, not 128
    }
}

// Overflow is silent in Java, the value simply wraps to the other end of the range with no warning or exception.

// A common mistake is using int to accumulate a sum that can realistically exceed about 2.1 billion, like a total byte count across millions of files. The sum silently overflows into a negative number instead of throwing an exception. Use long whenever a running total could plausibly grow that large.