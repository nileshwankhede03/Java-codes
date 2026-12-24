
public class ThrowStopsExecutionDemo {
    static void check(int value) {}
    public static void main(String[] args) {
        try {
            check(0);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
