import java.io.*;
// throws ही फक्त आधी दिलेली सूचना आहे, तर throw ही प्रत्यक्ष कृती आहे.
public class CheckedVsUncheckedThrows {

    // Compiles fine: NullPointerException is unchecked, throws is optional here
    static void mayNpe() {
        String s = null;
        System.out.println(s.length());
    }

    // Required: IOException is checked, this will not compile without throws
    static void mayFail() throws IOException {
        FileReader reader = new FileReader("data.txt");
        reader.close();
    }

    public static void main(String[] args) {

    }
}
