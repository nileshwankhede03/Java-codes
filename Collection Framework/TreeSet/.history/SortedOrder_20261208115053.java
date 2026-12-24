import java.util.*;

/*
Sorted List आणि TreeSet मधील फरक
हा फरक Collections.sort() वापरून Sort केलेल्या List पेक्षा महत्त्वाचा आहे.
- Sorted List: एकदा Collections.sort() वापरून Sort केली, तरी त्यानंतर नवीन Element शेवटी Add केल्यास List पुन्हा Unsorted होऊ शकते. पुन्हा Sort करावी लागते.
- TreeSet: नवीन Element Add किंवा Remove केल्यानंतरसुद्धा Sorted Order आपोआप Maintain होतो. त्यामुळे TreeSet कधीही Unsorted होत नाही.
*/
public class SortedOrder {
    public static void main(String[] args) {
        Set<String> names = new TreeSet<>();

        names.add("Max");
        names.add("Ann");
        names.add("Zoe");
        System.out.println(names); // [Ann, Max, Zoe]

        names.remove("Max");
        names.add("Ivy");
        System.out.println(names); // [Ann, Ivy, Zoe], still sorted
    }
}
