public class Retrun {
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Not allowed");
            return; // कोणतीही value return करत नाही. तो फक्त method लगेच stop करतो.
        }

        System.out.println("Allowed");
    }

    // Implicit Widening Example
    // Java काही compatible conversions automatically करू शकतो.

    static double getValue() {
        return 10;
    }

    public static void main(String[] args) {
        checkAge(3);

        System.out.println("Widening example : " + getValue());
    }
}
