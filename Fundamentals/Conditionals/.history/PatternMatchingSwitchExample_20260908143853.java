public class PatternMatchingSwitchExample {
    static String describe(Object obj) {
        return switch()
    }

    public static void main(String[] args) {
        System.out.println(describe(42));
        System.out.println(describe("hello"));
    }
}
