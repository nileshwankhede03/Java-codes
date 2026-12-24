import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileScoreValidator {

    static int readValidScore(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line = reader.readLine();
        reader.close();

        int score = Integer.parseInt(line);
        if (score < 0) {
            throw new IllegalArgumentException("Score cannot be negative: " + score);
        }

        return score;
    }

    public static void main(String[] args) {

        try {
            int score = readValidScore("score.txt");
            System.out.println("Valid score: " + score);
        } catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("File did not contain a valid number: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Score failed validation: " + e.getMessage());
        }
    }
}
