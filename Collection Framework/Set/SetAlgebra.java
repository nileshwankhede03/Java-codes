import java.util.*;

/*
1. Union – दोन्ही Sets मधील सर्व Unique Elements एकत्र करणे
addAll(other) वापरून दुसऱ्या Collection मधील सर्व Elements पहिल्या Set मध्ये Add केले जातात.

म्हणजेच, दोन्ही Sets मधील सर्व Unique Elements मिळतात.
2. Intersection – दोन्ही Sets मध्ये Common असलेले Elements
retainAll(other) वापरल्यास फक्त दोन्ही Sets मध्ये समान (Common) असलेले Elements ठेवले जातात आणि बाकीचे Elements काढून टाकले जातात.
3. Difference – पहिल्या Set मध्ये असलेले, पण दुसऱ्यामध्ये नसलेले Elements
removeAll(other) वापरल्यास दुसऱ्या Collection मध्ये असलेले Elements पहिल्या Set मधून Remove केले जातात.
*/
public class SetAlgebra {
    public static void main(String[] args) {
        Set<String> teamA = new HashSet<>(Set.of("Sam", "Max", "Ivy"));

        Set<String> teamB = new HashSet<>(Set.of("Max", "Ivy", "Zoe"));

        Set<String> union = new HashSet<>(teamA);
        union.addAll(teamB);

        System.out.println(union); // [Zoe, Max, Ivy, Sam]

        Set<String> intersection = new HashSet<>(teamA);
        intersection.retainAll(teamB);

        System.out.println(intersection); // [Max, Ivy]

        Set<String> difference = new HashSet<>(teamA);
        difference.removeAll(teamB);

        System.out.println(difference); // [Sam]
    }
}
