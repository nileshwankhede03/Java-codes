import java.io.IOException;
import java.sql.SQLException;

public class MultiCatchSyntax {
    static void loadConfiguration() throws IOException, SQLException {
        // reads a config file, then loads settings from a database
    }

    public static void main(String[] args) {
        try {
            loadConfiguration();
        } catch (IOException | SQLException e) {
            System.out.println("Could not load configuration: " + e.getMessage());
        }
    }
}
