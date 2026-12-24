import java.io.IOException;
import java.io.UncheckedIOException;

public class UncheckedWrappingDemo {
    static String readFirstLine(String path) {
        try {
            
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read "+ path , e);
        }
    }
}
