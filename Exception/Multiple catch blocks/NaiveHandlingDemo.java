import java.io.BufferedReader;
import java.io.FileReader;

public class NaiveHandlingDemo 
{
    public static void main(String[] args) 
    {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("score.txt"));
            String line = reader.readLine();
            int score = Integer.parseInt(line);
            reader.close();
            System.out.println("Score: " + score);
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }
}
