import java.util.*;

/*
List<?> म्हणजे काय?

एखाद्या व्यक्तीने तुम्हाला एक Bag दिली आणि सांगितले की यामध्ये काहीतरी सामान आहे.

तुम्हाला त्या Bag मध्ये काय आहे हे माहीत नाही.
- Bag मध्ये काय आहे हे माहीत नसले तरी Bag ची संख्या मोजू शकता.
- पण आत काय आहे हे माहीत नसताना नवीन वस्तू टाकणे सुरक्षित नाही.
- म्हणून Compiler नवीन Element Add करू देत नाही (फक्त null सोडून).
यालाच Unbounded Wildcard म्हणतात.

Interview साठी महत्त्वाचे:

List<?> represents a list of an unknown type. It can accept a list of any element type, but we cannot add any non-null element because the actual element type is unknown.

एक गोष्ट लक्षात ठेव: List<?> वापरायची जेव्हा आपल्याला List चा Type माहीत असण्याची गरज नसते आणि आपण फक्त त्यातील Data Read किंवा Size सारखी माहिती वापरणार असतो.
*/

public class UnboundedWildcards {
    public static void printSize(List<?> list) {
        System.out.println("size : " + list.size());
    }

    public static void main(String[] args) {
        // called with completely different element types, both are accepted

        printSize(new ArrayList<Integer>());
        printSize(new ArrayList<String>());
        printSize(new ArrayList<Object>());
    }
}
