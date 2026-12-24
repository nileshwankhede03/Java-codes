import java.io.IOException;

class DataSyncException extends Exception {
    DataSyncException(String message) {
        super(message);
    }

    DataSyncException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class ConstructorPatternDemo {

    static void syncWithRemote() throws IOException {
        throw new IOException("Connection reset");
    }

    public static void main(String[] args) {
        try {
            syncWithRemote();
        } catch (IOException e) {
            throw new DataSyncException("Failed to sync data with remote server ", e);
        }
    }
}
