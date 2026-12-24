/*
Java मधील Built-in Types आणि Comparable
Java मधील अनेक परिचित JDK classes आधीपासूनच Comparable interface implement करतात.
1. Integer – Comparable<Integer> implement करतो आणि numbers ची संख्यात्मक (Numerical) तुलना करतो.
2. String – Comparable<String> implement करतो आणि प्रत्येक character ची तुलना करून Lexicographical Order (शब्दकोशाप्रमाणे क्रम) निश्चित करतो.
3. Double – दशांश संख्यांची तुलना करतो.
4. Character – Characters ची तुलना करतो.
5. LocalDate – दोन तारखांची तुलना करून त्यांचा क्रम निश्चित करतो.
Collections.sort() सोबत Comparable चा उपयोग
याच कारणामुळे Collections.sort() हे कोणत्याही अतिरिक्त setup शिवाय List<Integer> किंवा List<String> वर काम करते.

कारण Integer आणि String या दोन्ही classes मध्ये Comparable आधीपासून implement केलेले आहे आणि त्यांचा Natural Ordering निश्चित केलेला आहे.
String, Integer किंवा आपण स्वतः तयार केलेले Custom Classes असोत, हे सर्व Comparable implement करून स्वतःचा Natural Ordering निश्चित करू शकतात.
*/
class Demo implements Comparable<Demo> {
    @Override
    public int compareTo(Demo other) {
        return Integer.compare(0, 0);
    }
}

public class ComparableDemo {
    public static void main(String[] args) {

    }
}
