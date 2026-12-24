/*
लक्षात ठेवण्याची Trick
Keyword	उपयोग
*static	Object शिवाय Method Call करता येते.
*final	Class Extend करता येत नाही.
*private constructor बाहेरून Object तयार करता येत नाही.
एका वाक्यात: Utility Class म्हणजे असा Class जो स्वतःचे Objects तयार करण्यासाठी नसून, इतर Objects किंवा Data वर काम करण्यासाठी Static Utility Methods उपलब्ध करून देतो.
*/
public final class MathUtils {
    private MathUtils() {
        // never instantiated, this constructor exists only to block "new MathUtils()"
    }

    public static int square(int n) {
        return n * n;
    }

    public static int cube(int n) {
        return n * n * n;
    }

    public static void main(String[] args) {
        // Usage, called directly on the class, no object ever created:
        int result = MathUtils.square(5);

        System.out.println(result);
    }

}