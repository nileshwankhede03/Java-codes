public class Retrun {
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Not allowed");
            return; // कोणतीही value return करत नाही. तो फक्त method लगेच stop करतो.
        }

        System.out.println("Allowed");
    }

    public static void main(String[] args) {
        checkAge(3);
    }
}
