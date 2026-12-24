
// Example: Unbounded T

public class ProblemWithT {
    public static <T> T max(T a, T b) {

        // Compile Error
        // Object class मध्ये compareTo() Method नाही.

        // return a.compareTo(b) > 0 ? a : b;

        return null;
    }

    public static void main(String[] args) {
        Integer result = max(10, 20);
        System.out.println(result);

        System.out.println(Solution.max(5, 9));
        System.out.println(Solution.max(9, 5));
    }
}
// <T extends Comparable<T> ha aahe bounded T. For interface and class `extends` ch use karaycha
// T extends Comparable<T> सांगते की T हा असा Type असला पाहिजे जो Comparable<T> Implement करतो.
class Solution {
    public static <T extends Comparable<T>> T max(T a, T b) {
        System.out.println("Inside max : " + a.compareTo(b));
        return a.compareTo(b) > 0 ? a : b;
    }
}

/*
Unbounded T vs Bounded T

Capability (क्षमता)	                                Unbounded T	                T extends Comparable<T>
T वर कोणते Methods वापरता येतात?	            फक्त Object चे Methods	        Object चे Methods + compareTo()
दोन Values ची थेट तुलना करता येते?	                "नाही  Compile Error"	               होय

Compiler ला तुलना करण्याची खात्री असते?                   	नाही	                        होय

लक्षात ठेवण्यासारखी महत्त्वाची गोष्ट
- T म्हणजे कोणताही Reference Type स्वीकारला जाऊ शकतो.
- T extends Comparable<T> म्हणजे फक्त असा Type स्वीकारला जाईल जो Comparable<T> Implement करतो.
- त्यामुळे Compiler ला compareTo() Method उपलब्ध असल्याची खात्री मिळते.
*/