import java.util.*;

/*
HashSet हा Set Interface implement करतो. त्यामुळे मागील Topic मध्ये आपण Set चे जे नियम शिकलो, ते सर्व नियम HashSet ला लागू होतात.

उदाहरणार्थ:
- No Duplicate Elements: Duplicate Elements Allow करत नाही.
- No Index-based Access: List प्रमाणे Index वापरून Elements Access करता येत नाहीत.
पण HashSet यामध्ये आणखी एक महत्त्वाची गोष्ट जोडतो: तो Internally HashMap वापरून Elements Store करतो.
HashSet Internally कसा काम करतो?
HashSet मध्ये आपण जेव्हा एखादा Element Add करतो, तेव्हा प्रत्यक्षात तो Element एका Hidden HashMap मध्ये Key म्हणून Store केला जातो.

त्या Key सोबत Java Internally एकच Shared Dummy Value Object वापरते. हा Dummy Value फक्त HashMap ची Key-Value ही रचना पूर्ण करण्यासाठी वापरला जातो.
*/
public class Demo {
    public static void main(String[] args) {

        Set<String> tags = new HashSet<>();

        tags.add("java");
        // public static final Object PRESENT = new Object(); (shared object as a Value)
        // map.put("java",PRESENT);

        tags.add("backend");
        tags.add(null); // HashSet allows one null element (because of HashMap)

        System.out.println(tags.contains("java")); // true
        System.out.println(tags.size()); // 3
    }
}