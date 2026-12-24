import java.util.HashMap;
import java.util.Map;

public class WordFrequency {
    public static void main(String[] args) {
        String text = "the cat sat on the mat the cat ran";
        String[] words = text.split(" ");

        Map<String, Integer> freMap = new HashMap<>();

        for (String word : words) {
            int count = freMap.getOrDefault(word, 0);
            freMap.put(word, count + 1);
        }

        // System.out.println(freMap); {the=3, mat=1, cat=2, sat=1, ran=1, on=1}

        for (Map.Entry<String, Integer> entry : freMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
// the: 3, cat: 2, sat: 1, on: 1, mat: 1, ran: 1 (order not guaranteed)
/*
 * merge() Method वापरून आपण आधी केलेली Counting Logic आणखी सोप्या आणि कमी Code
 * मध्ये लिहू शकतो.
 * 
 * आधी आपण काय करत होतो?
 * 1. getOrDefault() वापरून आधीची Value मिळवत होतो.
 * 2. त्या Value मध्ये 1 Add करत होतो.
 * 3. put() वापरून नवीन Value Store करत होतो.
 * पण merge() हे तिन्ही काम एकाच Method Call मध्ये करते.
 */

