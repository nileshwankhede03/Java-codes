import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class TaskCleanup {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>(List.of(
                "draft: done",
                "review: pending",
                "publish: pending",
                "archive: done"));

        ListIterator<String> lit = tasks.listIterator();

        while (lit.hasNext()) {
            String task = lit.next();
            if (task.endsWith("done")) {
                lit.remove(); // Finished tasks remove
            } else if (task.endsWith("review: pending")) {
                lit.set("review: overdue"); // Update task
            }
        }

        System.out.println(tasks);
    }
}
