public class EmptyCatch {
    public static void main(String[] args) {
        static void loadCache() {
    try {
        refreshFromDisk();
    } catch (IOException e) {
        // empty, the checked exception is silently discarded here
    }
}
    }
}
