class ArrayUtils {
    public static <T> T first(T[] array) {
        return array[0];
    }
}

public class TypeInferenceatCallSites {
    public static void main(String[] args) {
        Integer boxed = ArrayUtils.first(new Integer[] { 10, 20, 30 }); // T inferred as Integer, nothing extra written
        System.out.println(boxed); // 10

        // an explicit type witness, rarely needed but always legal
        Integer boxedExplicit = ArrayUtils.<Integer>first(new Integer[] { 10, 20, 30 });
        System.out.println(boxedExplicit);
    }
}
