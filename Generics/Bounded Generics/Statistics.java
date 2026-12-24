import java.util.ArrayList;
import java.util.List;

public class Statistics<T extends Number> {
    private final List<T> values = new ArrayList<>();

    public void add(T value) {
        values.add(value);
    }

    public double average() {
        double sum = 0;
        for (T value : values) {
            sum += value.doubleValue(); // legal because of the Number bound
        }

        return values.isEmpty() ? 0 : sum / values.size();

    }

    public static void main(String[] args) {
        Statistics<Integer> stats = new Statistics<>();
        stats.add(10);
        stats.add(20);
        stats.add(30);

        System.out.println(stats.average()); // 20.0
    }
}
