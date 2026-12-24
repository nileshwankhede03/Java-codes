
public class Traverse2DArray {
    public static void main(String[] args) {
        int[][] grid = {
                { 1, 2 },
                { 4, 5 },
                { 7, 8 }
        };

        // System.out.println(grid.length); // 3 for outer
        // System.out.println(grid[0].length); // 2 for inner length
        int sum = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                sum += grid[i][j];
            }
            System.out.println(sum);
        }
    }
}
