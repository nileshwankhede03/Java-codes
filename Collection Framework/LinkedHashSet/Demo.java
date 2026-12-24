import java.util.*;

/*
LinkedHashSet मध्ये Element Add करताना:
1. प्रत्येक Element चा hashCode() वापरून त्याचा Bucket शोधला जातो. हे HashSet प्रमाणेच होते.
2. Element योग्य Bucket मध्ये Store केला जातो.
3. त्याच वेळी Doubly Linked List मध्ये त्या Element ची Entry जोडली जाते.
4. ही Linked List Elements चा Insertion Order जतन करते.

*Linked List ही फक्त Insertion Order लक्षात ठेवण्यासाठी अतिरिक्त व्यवस्था आहे.
*LinkedHashSet Internal Bucket Layout ऐवजी Doubly Linked List चा वापर करते.
*महत्त्वाचे: Internal Hash Table ची Capacity वाढली किंवा Resize झाली, तरीसुद्धा Insertion Order बदलत नाही. कारण Iteration हे Bucket Positions वर अवलंबून नसून Linked List वर अवलंबून असते.

*/
public class Demo {
    public static void main(String[] args) {
        Set<String> tags = new LinkedHashSet<>();

        tags.add("java");
        tags.add("web");
        tags.add("api");
        System.out.println(tags); // [java, web, api], always in this order
    }
}