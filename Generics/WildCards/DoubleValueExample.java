public class DoubleValueExample {
    public static void main(String[] args) {
        Integer intObj = 42;
        Float floatObj = 12.34f;
        Double doubleObj = 99.99;

        // Converting wrapper objects to primitive double
        double d1 = intObj.doubleValue(); // 42.0
        double d2 = floatObj.doubleValue(); // 12.34000015258789
        double d3 = doubleObj.doubleValue(); // 99.99

        System.out.println("From Integer: " + d1);
        System.out.println("From Float: " + d2);
        System.out.println("From Double: " + d3);
    }
}
// From Integer: 42.0
// From Float: 12.34000015258789
// From Double: 99.99