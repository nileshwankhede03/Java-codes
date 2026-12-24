import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/*
लक्षात ठेवा:
- shuffle(list) → Random order.
- shuffle(list, random) → स्वतःचा Random object वापरून shuffle.
- new Random(42) → Fixed Seed मुळे result पुन्हा reproduce करता येतो.
Real-life example: Unit Test मध्ये प्रत्येक वेळी वेगवेगळा shuffle result आला, तर test inconsistent होऊ शकतो. Fixed Seed वापरल्यामुळे test predictable बनतो.
*/
public class ShufflingAndMinMaxX {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 40, 50));

        Random random = new Random(42);

        Collections.shuffle(numbers, random);

        System.out.println(numbers);
    }
}