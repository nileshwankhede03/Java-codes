
/*
TreeSet हे NavigableSet Interface सुद्धा Implement करते.
त्यामुळे Sorted Order चा फायदा घेऊन TreeSet काही खास Navigation Methods देते. या Methods च्या मदतीने आपल्याला संपूर्ण Set Traverse न करता Smallest, Largest किंवा एखाद्या Value च्या जवळची Value शोधता येते.

Method	                        काय Return करते?
*first()	                    Set मधील सर्वात लहान Element
*last()	                    Set मधील सर्वात मोठे Element
*higher(value)	            दिलेल्या Value पेक्षा काटेकोरपणे मोठी (Strictly Greater) असलेली सर्वात लहान Value
*lower(value)	            दिलेल्या Value पेक्षा काटेकोरपणे लहान (Strictly Smaller) असलेली सर्वात मोठी Value
*ceiling(value)	            दिलेल्या Value पेक्षा मोठी किंवा समान असलेली सर्वात लहान Value
*floor(value)	            दिलेल्या Value पेक्षा लहान किंवा समान असलेली सर्वात मोठी Value

जर higher(), lower(), ceiling() किंवा floor() ला योग्य Element सापडला नाही, तर ते null Return करतात.
तसेच, Set रिकामा असताना first() किंवा last() Call केल्यास NoSuchElementException येतो.
*/

import java.util.*;

public class UsefulNavigationMethods {
    public static void main(String[] args) {
        TreeSet<Integer> scores = new TreeSet<>();

        scores.add(10);
        scores.add(25);
        scores.add(40);
        scores.add(55);

        // 10 → 25 → 40 → 55

        System.out.println(scores.first()); // 10
        System.out.println(scores.last()); // 55
        System.out.println(scores.higher(25)); // 40, smallest strictly greater than 25
        System.out.println(scores.floor(30)); // 25, largest less than or equal to 30
    }
}
