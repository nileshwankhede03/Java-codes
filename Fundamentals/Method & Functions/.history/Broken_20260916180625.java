
public class Broken {
    public static void countDown(int n) {
        System.out.println(n);
        countDown(n - 1); // never checks for a base case, never stops
    }

    public static void main(String[] args) {
        countDown(5); // eventually throws StackOverflowError
    }
}