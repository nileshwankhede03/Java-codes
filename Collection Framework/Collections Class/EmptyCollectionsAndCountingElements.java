
/*
1. Collections.emptyList()
ही method आपल्याला एक Immutable आणि Permanently Empty List return करते.
म्हणजेच, ही List नेहमी रिकामी असते आणि त्यामध्ये कोणताही नवीन element add किंवा remove करता येत नाही.
ही method का वापरतात?

समजा, एखाद्या method मधून आपल्याला रिकामी List return करायची आहे.
त्यासाठी प्रत्येक वेळी नवीन ArrayList तयार करण्याची गरज नाही.
आपण थेट Collections.emptyList() वापरू शकतो.

त्यामुळे:
- नवीन ArrayList तयार करण्याची गरज नाही.
- Caller ला result null आहे का हे check करण्याची गरज नाही.
- मिळालेली List modify करता येत नाही.
*/

import java.util.Collections;
import java.util.List;

public class EmptyCollectionsAndCountingElements {
    public static void main(String[] args) {
        List<String> nothing = Collections.emptyList();

        System.out.println(nothing.size()); // 0

        // nothing.add("Nilesh"); // throws java.lang.UnsupportedOperationException कारण
        // emptyList() ने दिलेली List Immutable आहे.

        List<String> colors = List.of("red", "blue", "red", "green", "red");
        System.out.println(Collections.frequency(colors, "red")); // 3
    }
}
