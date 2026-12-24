import java.io.IOException;

public class EmptyCatch {
    static void refreshFromDisk() throws IOException {
    }

    static void loadCache() {
        try {
            refreshFromDisk();
        } catch (IOException e) {
            // empty, the checked exception is silently discarded here
        }
    }
}
