
public class IfElse {
    public static void checkAge(int age) {
        // Example: Unnecessary else
        if (age < 18) {
            System.out.println("Not Eligible");
            return;
        } else {
            System.out.println("Eligible");
        }

        // Cleaner Version ✅
        if (age < 18) {
            System.out.println("Not Eligible");
            return;
        }

        System.out.println("Eligible");
    }

    public static void main(String[] args) {
        checkAge(23);
    }
}
