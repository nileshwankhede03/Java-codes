public class AgeValidator {
    public static boolean isValidAge(int age) {
        if (age < 0) {
            return false;
        }

        if (age >= 150) {
            return false;
        }

        return true;
    }
}
