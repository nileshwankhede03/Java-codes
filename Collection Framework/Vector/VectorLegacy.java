import java.util.Vector;

public class VectorLegacy {
    public static void main(String[] args) {
        Vector<String> legacy = new Vector<>();

        legacy.addElement("Sam"); // legacy method name from Java 1.0
        legacy.add("Max"); // modern List method, added after the retrofit

        System.out.println(legacy.elementAt(0)); // legacy accessor
        System.out.println(legacy.get(1)); // modern List accessor, same result
    }
}
