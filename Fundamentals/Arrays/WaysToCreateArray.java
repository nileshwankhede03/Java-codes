// The Three Ways to Initialize an Array
// Form 1: declare, then assign each index individually
// Form 2: declare and instantiate with an initializer list
// Form 3: array literal shorthand, legal only at the point of declaration

public class WaysToCreateArray {
    public static void main(String[] args) {
        // Form 1: declare, then assign each index individually

        int[] a = new int[3];
        a[0] = 10;
        a[1] = 20;
        a[3] = 30;

        // Form 2: declare and instantiate with an initializer list
        int[] b = new int[] { 10, 20, 30 };

        // Form 3: array literal shorthand, legal only at the point of declaration
        int[] c = { 10, 20, 30 };
    }
}
