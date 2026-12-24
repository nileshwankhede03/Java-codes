public class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static void printResult(String label, int value) {
        System.out.println(label + value);
    }

    public static void main(String[] args) {
        int sum = add(5, 2);
        printResult("Sum : ", sum);

        int difference = subtract(5, 2);
        printResult("Difference : ", difference);
    }
}
