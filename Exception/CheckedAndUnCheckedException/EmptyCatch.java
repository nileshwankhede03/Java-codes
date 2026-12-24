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

// catch (IOException e) { } compiles cleanly and satisfies the compiler, while
// completely hiding a real failure from anyone who will ever debug this code
// later. This exact pattern, a checked exception caught and silently discarded
// just to make the code compile, is the single most cited criticism in the
// debate over whether checked exceptions actually improve reliability in
// practice.