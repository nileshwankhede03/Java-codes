public class Retrun {
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Not allowed");
            return;
        }

        System.out.println("Allowed");
    }

    public static void main(String[] args) {
        checkAge(23);
    }
}
