public class SumAndAverage {
    public static void main(String[] args) {
        int[] scores = { 90, 85, 78, 92, 88 };
        int sum = 0;

        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }

        double average = (double) sum / scores.length;
        System.out.println("Total: " + sum);
        System.out.println("Average: " + average);
    }
}
