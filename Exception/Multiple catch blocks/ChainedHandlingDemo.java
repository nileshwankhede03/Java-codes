import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ChainedHandlingDemo {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("score.txt"));
            String line = reader.readLine();
            int score = Integer.parseInt(line);
            reader.close();
            System.out.println("Score: " + score);
        } catch (IOException e) {
            System.out.println("Could not read score.txt: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("score.txt did not contain a valid number: " + e.getMessage());
        }
    }
}
