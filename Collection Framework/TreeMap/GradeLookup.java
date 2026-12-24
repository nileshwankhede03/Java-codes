import java.util.Map;
import java.util.TreeMap;

/*
लक्षात ठेवण्यासारखे
- floorKey() → फक्त Key मिळवते.
- floorEntry() → Key + Value दोन्ही मिळवते.
- floorEntry() वापरल्यामुळे आपल्याला वेगळे get() करण्याची गरज नाही.
- Grade Boundary Lookup सारख्या problems मध्ये TreeMap खूप उपयोगी ठरतो.
*/
public class GradeLookup {
    public static void main(String[] args) {
        TreeMap<Integer, String> boundaries = new TreeMap<>();
        boundaries.put(0, "F");
        boundaries.put(60, "D");
        boundaries.put(70, "C");
        boundaries.put(80, "B");
        boundaries.put(90, "A");

        int[] scores = { 95, 78, 60, 42 };
        for (int score : scores) {
            Map.Entry<Integer, String> boundary = boundaries.floorEntry(score);
            // System.out.println(boundary); 95 -> A
            System.out.println(score + " -> " + boundary.getValue());
        }
    }
}
