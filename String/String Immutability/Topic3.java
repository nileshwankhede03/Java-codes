
public class Topic3 {
    public static void main(String[] args) {
        String path = "/safe-folder/data.txt";

        // Step 1: Validate the path
        if (isAllowedPath(path)) {

            // Step 2: Open the file
            openFile(path);
        }
    }
}