// String तयार करण्याच्या दोन पद्धती: Literal vs new String()
// 1. String Literal
// Double quotes (" ") मध्ये थेट Text लिहून String तयार करणे.

// Java मध्ये String Literal साठी String Pool वापरला जातो. समान Content असलेला String आधीच Pool मध्ये उपलब्ध असेल, तर Java त्याच Object चा Reference पुन्हा वापरू शकतो.

// 2. new String()
// new String() वापरल्यास नवीन String Object तयार केला जातो.

public class Topic2 {
    public static void main(String[] args) {
        String a = "Java"; // checks the pool, reuses if present

        String b = new String("Java"); // always a brand new object, pool is skipped

        System.out.println(a); // Java
        System.out.println(b); // Java

        System.out.println(a.length()); // 4, both behave identically for content and methods

        // 2 more use case of String
        char[] letters = { 'J', 'a', 'v', 'a' };
        String s1 = new String(letters);
        System.out.println(s1);

        byte[] data = { 65, 66, 67 };
        String s2 = new String(data, java.nio.charset.StandardCharsets.UTF_8);
        System.out.println(s2);
    }
}