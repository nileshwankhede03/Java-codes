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
    }
}
