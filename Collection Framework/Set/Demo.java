import java.util.*;

/*
लक्षात ठेवा:
- फक्त Unique Elements पाहिजेत आणि Order महत्त्वाचा नाही → HashSet
- Unique Elements सोबत Insertion Order सुद्धा हवा → LinkedHashSet
- Unique Elements सोबत Sorted Order हवा → TreeSet
*/

public class Demo {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>(); // generally used

        tags.add("java");
        tags.add("backend");

        System.out.println(tags); // [java, backend]
    }
}
