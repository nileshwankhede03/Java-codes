public class Formatter {
    public static String format(int value) {
        return "int : " + value;
    }

    public static String format(int value, String label) {
        return label + " : " + value;
    }

    public static String format(String value, int repeatCount) {
        return value.repeat(repeatCount);
    }

    public static void main(String[] args) {
        System.out.println(format(12));
        System.out.println(format(12, "Integer"));
        System.out.println(format("12", "Integer"));

    }
}
