public class GridSearchWithLabeledBreak {
    public static void main(String[] args) {
        int[][] grid = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };
        int target = 5;
        boolean found = false;

        search:
         for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == target) {
                    found = true;
                    break search;
                }
            }
        }

        System.out.println("Target found: " + found);
    }
}
