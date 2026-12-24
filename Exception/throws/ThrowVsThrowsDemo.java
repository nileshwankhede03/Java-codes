import java.io.*;

public class ThrowVsThrowsDemo {
    static void readConfig(boolean fail) throws IOException {
        if (fail) {
            throw new IOException("Config file is corrupted");
        }

        System.out.println("Config loaded");
    }
}
