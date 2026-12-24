import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class CombinedCatchDemo {

    static void loadEverything() throws IOException, SQLException {
        // ...
    }

    public static void main(String[] args) {
        try {
            loadEverything();
        } catch (FileNotFoundException e) {
            System.out.println("Config file is missing entirely: " + e.getMessage());

        } catch (IOException | SQLException e) {
            System.out.println("Could not load configuration: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected failure: " + e.getMessage());
        }
    }
}
