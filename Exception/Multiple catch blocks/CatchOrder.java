// catch order 
// child -> parent -> grandParent

public class CatchOrder {
    public static void main(String[] args) {
        try {
            int[] values = { 10, 20, 30 };
            System.out.println(values[10] / 0);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic problem: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index problem: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Some other runtime problem: " + e.getMessage());
        }
        // Index problem: Index 10 out of bounds for length 3
    }
}
