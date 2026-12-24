
/*
आपण आतापर्यंत Iterator interface शिकलो. Iterator च्या मदतीने आपण Collection मधील elements फक्त एका दिशेने म्हणजेच Forward Direction मध्ये access करू शकतो.
पण आपल्याला जर List मधील elements पुढे आणि मागे दोन्ही दिशेने access करायचे असतील, तर आपण ListIterator वापरतो.
प्रत्येक List मध्ये listIterator() नावाची method उपलब्ध असते. ही method आपल्याला ListIterator<T> object return करते.

ListIterator हा Iterator interface चाच advanced प्रकार आहे. तो Iterator मधील सर्व methods support करतो आणि त्यासोबत काही अतिरिक्त methods देखील देतो.
ListIterator मधील अतिरिक्त Methods
1. hasPrevious(): मागे जाण्यासाठी एखादा element उपलब्ध आहे का, हे तपासते.
2. previous(): मागील element return करते आणि Iterator ची position मागे सरकवते.
3. add(element): सध्याच्या Iterator position वर नवीन element insert करते.
4. set(element): next() किंवा previous() ने सर्वात शेवटी return केलेला element replace करते.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorBidirectionalTraversal {
    public static void main(String[] args) {
        List<String> tasks = new ArrayList<>(List.of("draft", "review", "publish"));

        ListIterator<String> lit = tasks.listIterator();

        while (lit.hasNext()) {
            String task = lit.next();
            if (task.equals("review")) {
                lit.set("peer-review"); // replaces "review" in place
            }
        }

        while (lit.hasPrevious()) {
            System.out.println(lit.previous()); // walks back to front: publish, peer-review, draft
        }
    }
}
