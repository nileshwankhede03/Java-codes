
// Just like a one-dimensional array, a 2D array can be filled with real starting values in three equivalent ways. The nested form simply wraps one set of curly braces inside another, one inner group per row.

public class Initialization2DArray {
    public static void main(String[] args) {
        // Form 1: new with explicit row and column counts, default values
        int[][] a = new int[2][3];

        // Form 2: new with a nested initializer list
        int[][] b = new int[][] {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        // Form 3: nested array literal shorthand, legal only at declaration
        int[][] c = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        System.out.println(c[1][2]); // row 1, column 2: 6
        grid[0][0] = 99;          // overwrite the first element
    }
}
