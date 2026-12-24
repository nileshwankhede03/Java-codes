/*
*लक्षात ठेवा: <T> हे Generic Method Declare करते, तर त्यानंतर वापरलेले T हे त्या Method चा Return Type किंवा Parameter Type दर्शवते.
*/
public class GenericMethodSyntax {
    // <T> Method चा स्वतःचा Type Parameter Declare करतो.
    // T Return Type म्हणून वापरले आहे.
    // identity Method चे नाव.
    // (T value) Parameter चा Data Type म्हणून T वापरले आहे.

    public static <T> T identity(T value) {
        return value;
    }

}
