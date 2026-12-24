
/*
Collections.unmodifiableList(list) ही method आपल्याला दिलेल्या existing List भोवती एक Read-Only View (फक्त वाचता येणारा wrapper) तयार करते.

म्हणजेच, त्या wrapper च्या मदतीने आपण List मधील elements वाचू शकतो, पण त्यात बदल करू शकत नाही.

Read Operations चालतात:
- get() – Element मिळवणे.
- size() – List मधील elements ची संख्या.
- Iteration – Elements एकेक करून वाचणे.

Modification Operations केल्यास Exception येतो:
- add() – नवीन element add करणे.
- remove() – Element delete करणे.
- set() – Element update करणे.
या operations मुळे UnsupportedOperationException येतो.
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReadOnlyView {
    public static void main(String[] args) {
        List<String> mutable = new ArrayList<>(List.of("red", "green", "blue"));

        List<String> readOnly = Collections.unmodifiableList(mutable);

        System.out.println(readOnly.get(1)); // green

        // readOnly.add("yellow"); // throws java.lang.UnsupportedOperationException
    }
}
