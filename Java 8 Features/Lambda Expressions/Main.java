import java.util.*;

public class Main {
    public static void main(String[] args) {

        Comparator<String> byLengthThenAlphabetical = (a, b) -> {
            int lengthCompare = Integer.compare(a.length(), b.length());

            if (lengthCompare != 0) {
                return lengthCompare;
            }

            return a.compareTo(b);
        };

        List<String> words = new ArrayList<>(List.of("pear", "fig", "apple", "kiwi"));

        words.sort(byLengthThenAlphabetical);

        System.out.println(words);
    }
}