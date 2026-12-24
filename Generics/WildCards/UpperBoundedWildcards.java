import java.util.List;

public class UpperBoundedWildcards {

    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }

        // numbers.add(5); // does not compile, the real element type is unknown
        return total;
    }

    public static void main(String[] args) {
        List<Integer> ints = List.of(1, 2, 3);
        List<Double> doubles = List.of(1.5, 2.5);

        System.out.println(sum(ints)); // 6.0
        System.out.println(sum(doubles)); // 4.0
    }
}