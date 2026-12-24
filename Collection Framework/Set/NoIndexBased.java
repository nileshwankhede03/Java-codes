import java.util.HashSet;
import java.util.Set;

/*
Set Elements चा Order लक्षात ठेवण्याची कोणतीही Guarantee देत नाही. त्यामुळे List प्रमाणे Set मध्ये खालील Methods उपलब्ध नसतात:
- get(index) – दिलेल्या Index वरील Element मिळवणे.
- indexOf(value) – दिलेल्या Value चा Index शोधणे.
हे Methods List मध्ये उपलब्ध आहेत, कारण List प्रत्येक Element ची Position लक्षात ठेवते.

Set मध्ये Elements Access करण्याचे मुख्यतः दोन मार्ग आहेत:

1. Iteration वापरून

for-each Loop किंवा Iterator वापरून प्रत्येक Element एक-एक करून Access करू शकतो.
for (String tag : tags) {
    System.out.println(tag);
}
2. contains(value) वापरून

एखादी Specific Value Set मध्ये अस्तित्वात आहे की नाही, हे तपासण्यासाठी contains() वापरतो.
System.out.println(tags.contains("java"));
हा एखादा Missing Feature नसून विचारपूर्वक घेतलेला Design Trade-off आहे.

Index-based Access सोडल्यामुळेच पुढील Topic पासून आपण शिकणार असलेल्या सर्वात जलद Set Implementations पैकी काहींना Set कितीही मोठा झाला तरी एखादी Value अस्तित्वात आहे की नाही, हे तपासण्यासाठी जवळपास Constant Time (Near O(1)) लागू शकतो.

म्हणजेच, Set मध्ये Index वापरून Element मिळवण्याची सुविधा नसली, तरी एखादा Element अस्तित्वात आहे का हे तपासणे अधिक कार्यक्षम बनते.
*/
public class NoIndexBased {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();

        tags.add("java");
        tags.add("backend");
        tags.add("collections");

        // No get(index) exists on Set. The only ways in are iteration and contains().
        for (String tag : tags) {
            System.out.println(tag);
        }
        /*
         * java
         * collections
         * backend
         */

        System.out.println(tags.contains("backend")); // true
    }
}
