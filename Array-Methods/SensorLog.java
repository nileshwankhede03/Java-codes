import java.util.Arrays;

public class SensorLog {
    public static void main(String[] args) {
        int[] readings = { 68, 70, 0, 72, 75, 0, 74 }; // 0 marks a missing sensor reading

        int[] original = Arrays.copyOf(readings, readings.length);

        Arrays.fill(readings, 2, 3, 71); // patch the missing reading at index 2
        Arrays.fill(readings, 5, 6, 73); // patch the missing reading at index 5

        System.out.println(Arrays.toString(original)); // [68, 70, 0, 72, 75, 0, 74]
        System.out.println(Arrays.toString(readings)); // [68, 70, 71, 72, 75, 73, 74]
        System.out.println(Arrays.equals(original, readings)); // false, the log was patched

        int[] lastThreeDays = Arrays.copyOfRange(readings, 4, 7);
        System.out.println(Arrays.toString(lastThreeDays)); // [75, 73, 74]

        int[] sortedReadings = Arrays.copyOf(readings, readings.length);
        Arrays.sort(sortedReadings);

        System.out.println(Arrays.binarySearch(sortedReadings, 72)); // the index of 72 once sorted

    }
}
