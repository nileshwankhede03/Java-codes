// 3 things ALWAYS check:

// 1. Base case kya hai?

// 2. Recursive call problem ko genuinely smaller bana raha hai?

// 3. Recursive result ko current answer mein kaise use karunga?

// And one very useful rule:

// Recursion ko poora mentally execute mat karo. Bas trust karo ki smaller recursive call apna correct answer return karegi. Phir us answer se current problem ka answer banao.
public class Broken {
    public static void countDown(int n) {
        System.out.println(n);
        countDown(n - 1); // never checks for a base case, never stops
    }

    public static void main(String[] args) {
        countDown(5); // eventually throws StackOverflowError
    }
}