import java.util.ArrayDeque;

public class BackingArray {
    public static void main(String[] args) {
        ArrayDeque<Integer> defaultCapacity = new ArrayDeque<>(); // starts with a small internal array
        ArrayDeque<Integer> sized = new ArrayDeque<>(100); // starts with room for about 100 elements
    }
}
