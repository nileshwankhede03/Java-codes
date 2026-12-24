// लक्षात ठेवा
// - throw चा वापर स्वतःहून Exception Throw करण्यासाठी होतो.
// - throw नंतर Exception Object लिहिणे आवश्यक आहे.
// - throw Execute झाल्यानंतर त्या Block मधील पुढील Statements Execute होत नाहीत.
// - Exception try-catch ने Handle होऊ शकते किंवा Caller Method कडे Propagate होऊ शकते.
public class ThrowBasicDemo {
    public static void main(String[] args) {
        int age = -5;
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }

        System.out.println("Age is valid: " + age);
    }
}
// Exception in thread "main" java.lang.IllegalArgumentException: Age cannot be
// negative: -5
