
class Task implements Comparable<Task> {
    String name;
    int priority; // lower number means more urgent

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public int compareTo(Task other) {
        return 1;
    }
}

public class TaskScheduler {
    public static void main(String[] args) {

    }
}
