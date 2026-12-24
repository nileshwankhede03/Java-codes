import java.util.PriorityQueue;
import java.util.Queue;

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

        System.out.println(scheduler);
        /*
        
        */
    }
}
