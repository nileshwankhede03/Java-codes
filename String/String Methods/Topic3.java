
/*
Searching Inside a String: indexOf() and contains()

indexOf(text) scans left to right and returns the index of the first occurrence of text, or negative one if it never appears at all. It never throws for a missing match, so the caller has to explicitly check for the negative one return value.

contains(text) is simpler to read at a call site when the exact position does not matter, it just returns a boolean, and under the hood it is implemented on top of indexOf(), checking whether the result is not negative one.
*/
public class Topic3 {
    public static void main(String[] args) {
        // String name = "Nilesh";
        // System.out.println(name.indexOf('Q')); // -1

        String sentence = "hello world";
        //                 012345678910
        System.out.println(sentence.indexOf("world")); // 6
        System.out.println(sentence.indexOf("java")); // -1
        System.out.println(sentence.contains("world")); // true
        System.out.println(sentence.contains("java"));  // false

    }
}