public class SkipFlaggedRows {
    public static void main(String[] args) {
        int[][] data = {
                { 5, 8, 2 },
                { 4, -1, 9 },
                { 7, 3, 6 }
        };

        search: for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] < 0) {
                    System.out.println("Row " + i + " has invalid data, skipping it entirely & value was : "+data
                        
                    );
                    continue search;
                }
                System.out.println("Processing value " + data[i][j]);
            }
        }
    }
}
