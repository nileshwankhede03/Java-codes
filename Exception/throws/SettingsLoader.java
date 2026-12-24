import java.io.*;

public class SettingsLoader {

    static String loadSettings(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String firstLine = reader.readLine();
        reader.close();
        return firstLine;
    }

    static void run() throws IOException {
        String settings = loadSettings("app.settings");
        System.out.println("Loaded: " + settings);
    }

    public static void main(String[] args) {
        try {
            run();
        } catch (IOException e) {
            System.out.println("Failed to start, could not load settings: " + e.getMessage());
        }
    }
}
