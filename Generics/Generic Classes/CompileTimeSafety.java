public class CompileTimeSafety {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>("Amit");

        // stringBox.setContent(42); // compile error: incompatible types
        // required: String, found: int
        // the mistake never reaches a running program at all
    }
}
