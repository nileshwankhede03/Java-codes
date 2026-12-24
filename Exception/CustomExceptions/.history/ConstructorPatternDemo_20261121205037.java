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

    static void syncWithRemote() throws IOException{
        throw new IOException();
    }

    public static void main(String[] args) {

    }
}
