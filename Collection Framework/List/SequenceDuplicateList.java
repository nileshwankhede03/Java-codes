import java.util.ArrayList;
import java.util.List;

public class SequenceDuplicateList {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>();
        tasks.add("Write report");
        tasks.add("Write report");
        tasks.add("Review code");

        System.out.println(tasks);

        // Prints: [Write report, Write report, Review code]
        // Insertion order is preserved, and the repeated task is kept as two entries.
    }
}
