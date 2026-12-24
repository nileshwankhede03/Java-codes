import java.io.FileReader;
import java.io.IOException;

public class ManualResourceClosingDemo {
    public static void main(String[] args) {
        FileReader reader = null;
        try {
            reader = new FileReader("data.txt");
            System.out.println("First character code: " + reader.read());
        } catch (IOException e) {
            System.out.println("Could not read data.txt: " + e.getMessage());
        }
        finally{
            if(reader != null){
                try {
                    reader.close();
                } catch (Exception e) {
                    System.out.println("Failed to close the reader: " + e.getMessage());
                }
            }
        }
    }
}
