import java.util.Arrays;

public class LabeledContinue {
    public static void main(String[] args) {
        int[][] grid = {
                { 1, 2, 3 },
                { -4, 5, 6 },
                { 7, -8, 9 },
        };

        // System.out.println(Arrays.toString(grid[0])); // [1, 2, 3]

        outerLoop: 
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] < 0) {
                    System.out.println("skipped row is : " + i);
                    continue outerLoop;
                }

                System.out.println(i);
            }
        }
    }
}
