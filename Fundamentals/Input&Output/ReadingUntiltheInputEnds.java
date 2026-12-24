import java.util.Scanner;

public class ReadingUntiltheInputEnds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (!line.isEmpty()) {
                System.out.println("Got : " + line);
            }
        }

        scanner.close();
    }
}
