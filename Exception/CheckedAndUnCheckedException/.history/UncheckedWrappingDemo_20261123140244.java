import java.io.IOException;
import java.io.UncheckedIOException;

public class UncheckedWrappingDemo {
    static String readFirstLine(String path) {
        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(path));
            String line = reader.readLine();
            reader.close();
            return line;
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read " + path, e);
        }
    }
}
