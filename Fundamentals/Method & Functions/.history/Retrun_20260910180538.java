public class Retrun {
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Not allowed");
            return; // this will immediately STOP
        }

        System.out.println("Allowed");
    }

    public static void main(String[] args) {
        checkAge(3);
    }
}
