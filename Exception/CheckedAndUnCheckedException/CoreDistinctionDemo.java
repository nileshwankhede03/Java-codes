import java.io.IOException;

public class CoreDistinctionDemo {
    // Checked: this will not compile without a try-catch or throws IOException
    static void readFile() throws IOException {
        java.io.FileReader reader = new java.io.FileReader("data.txt");
        reader.close();
    }

    // Unchecked: this compiles fine even though a NullPointerException is possible
    static void mayNpe(String text) {
        System.out.println(text.length());
    }
}
