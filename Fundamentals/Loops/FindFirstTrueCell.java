public class FindFirstTrueCell {
    public static void main(String[] args) {
        boolean[][] flags = {
                { false, false, false },
                { false, true, false },
                { false, false, true }
        };

        int foundRow = -1;
        int foundCol = -1;

        search: for (int i = 0; i < flags.length; i++) {
            for (int j = 0; j < flags[i].length; j++) {
                if (flags[i][j]) {
                    foundRow = i;
                    foundCol = j;
                    break search;
                }
            }
        }

        System.out.println("First true cell at row " + foundRow + ", col " + foundCol);

    }
}
