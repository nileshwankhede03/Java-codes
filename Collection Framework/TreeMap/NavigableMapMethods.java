import java.util.TreeMap;

public class NavigableMapMethods {
    public static void main(String[] args) {
        TreeMap<Integer, String> events = new TreeMap<>();

        events.put(10, "start");
        events.put(20, "checkpoint");
        events.put(50, "midpoint");
        events.put(80, "checkpoint");
        events.put(90, "finish");

        System.out.println(events); // {10=start, 20=checkpoint, 50=midpoint, 80=checkpoint, 90=finish}
        System.out.println(events.firstKey()); // 10
        System.out.println(events.lastKey()); // 90
        System.out.println(events.higherKey(50)); // 80
        System.out.println(events.floorKey(60)); // 50, largest key at or below 60
    }
}
