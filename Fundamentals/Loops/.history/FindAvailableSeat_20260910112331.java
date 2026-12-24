public class FindAvailableSeat {
    public static void main(String[] args) {
        boolean[][] occupied = {
                { true, true, true },
                { true, false, true },
                { true, true, true }
        };
        int seatRow = -1;
        int seatCol = -1;

        search: for (int i = 0; i < occupied.length; i++) {
            for (int j = 0; j < occupied[i].length; j++) {
                if (!occupied[i][j]) {
                    seatRow = i;
                    seatCol = j;
                    break search;
                }
            }
        }

        if (seatRow != -1) {
            System.out.println("Available seat: row " + seatRow + ", col " + seatCol);
        } else {
            System.out.println("No seats available");

        }
    }
}
