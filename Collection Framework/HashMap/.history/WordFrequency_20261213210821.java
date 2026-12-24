import java.util.HashMap;
import java.util.Map;

public class WordFrequency {
    public static void main(String[] args) {
        String text = "the cat sat on the mat the cat ran";
        String[] words = text.split(" ");

        Map<String,Integer> freMap = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            
        }
    }
}
// the: 3, cat: 2, sat: 1, on: 1, mat: 1, ran: 1 (order not guaranteed)
