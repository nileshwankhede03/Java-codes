import java.util.PriorityQueue;
import java.util.Queue;
// A task scheduler never needs its own sorting logic, poll always surfaces the most urgent task.

class Task implements Comparable<Task> {
    String name;
    int priority; // lower number means more urgent

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public int compareTo(Task other) {
        return Integer.compare(this.priority, other.priority); // asc compare
    }

    @Override
    public String toString() {
        return "Task [name=" + name + ", priority=" + priority + "]";
    }

}

public class TaskScheduler {
    public static void main(String[] args) {
        Queue<Task> scheduler = new PriorityQueue<>();
        scheduler.offer(new Task("Send weekly report", 3));
        scheduler.offer(new Task("Fix production outage", 1));
        scheduler.offer(new Task("Update documentation", 5));
        scheduler.offer(new Task("Deploy security patch", 2));

        // System.out.println(scheduler); Min-Heap tree nusar op yenar
        /*
         * [Task [name=Fix production outage, priority=1],
         * Task [name=Deploy security patch, priority=2],
         * Task [name=Update documentation, priority=5],
         * Task [name=Send weekly report, priority=3]]
         */

        while (!scheduler.isEmpty()) {
            Task next = scheduler.poll();
            System.out.println(next.priority + " : " + next.name);
        }

        // 1 : Fix production outage
        // 2 : Deploy security patch
        // 3 : Send weekly report
        // 5 : Update documentation

    }
}
