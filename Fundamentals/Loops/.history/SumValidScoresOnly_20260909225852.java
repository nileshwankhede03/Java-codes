public class SumValidScoresOnly {
    public static void main(String[] args) {
        int[] scores = { 85, -1, 92, -5, 78 };
        int sum = 0;
        int validCount = 0;

        for (int score : scores) {
            if (score < 0) {
                continue; // skip invalid entries entirely
            }
            sum += score;
            validCount++;
        }

        double average = (double) sum / validCount;
        System.out.println("Average of valid scores: " + average);
    }
}
