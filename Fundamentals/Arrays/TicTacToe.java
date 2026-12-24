public class TicTacToe {
    public static void main(String[] args) {
        char[][] board = {
                { 'X', 'O', 'X' },
                { 'O', 'X', 'O' },
                { 'X', 'O', 'X' }
        };

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }

        // 6. Getting Dimensions: Rows and Columns
        // Because a 2D array is really an outer array of row arrays, there is no single
        // length field that reports both dimensions at once. Instead, grid.length gives
        // the number of rows, and grid at a specific row index, then length, gives the
        // number of columns in that particular row.

        int[][] grid = new int[3][5];
        System.out.println(grid.length); // 3, number of rows
        System.out.println(grid[0].length); // 5, number of columns in row 0
        // The number of columns in row 0 specifically.

        // 3D array
        int[][][] cube = new int[2][3][4];
        System.out.println(cube.length); // 2
        System.out.println(cube[0].length); // 3
        System.out.println(cube[0][0].length); // 4

        // int[][][] cube = {
        // {
        // { 1, 2, 3, 4 },
        // { 5, 6, 7, 8 },
        // { 9, 10, 11, 12 }
        // },
        // {
        // { 13, 14, 15, 16 },
        // { 17, 18, 19, 20 },
        // { 21, 22, 23, 24 }
        // }
        // };

        int[][] jagged = new int[3][]; // 3 rows, no columns allocated yet

        jagged[0] = new int[] { 1, 2 };
        jagged[1] = new int[] { 1, 2, 3, 4 };
        jagged[2] = new int[] { 1 };
    }
}
