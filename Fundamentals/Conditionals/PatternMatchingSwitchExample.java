public class PatternMatchingSwitchExample {
    static String describe(Object obj) {
        return switch (obj) {
            case Integer i -> "An integer worth " + i;
            case String var -> "A string of length " + var.length();
            default -> "Something else";
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(42));
        System.out.println(describe("hello"));
    }
}
