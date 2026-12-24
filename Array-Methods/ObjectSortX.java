import java.util.*;

public class ObjectSortX {
    public static void main(String[] args) {
        String[] words = { "banana", "kiwi", "apple", "fig" };

        Arrays.sort(words, (a, b) -> a.length() - b.length());
        System.out.println(Arrays.toString(words)); // sorted shortest to longest

        
    }
}