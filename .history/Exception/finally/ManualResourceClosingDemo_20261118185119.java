import java.io.FileReader;
import java.io.IOException;

public class ManualResourceClosingDemo {
    public static void main(String[] args) {
        FileReader reader = null;
        try {
            reader = new FileReader("null")
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
