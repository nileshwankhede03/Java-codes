
// char holds exactly one 16-bit Unicode character, written in single quotes, like char grade = 'A';. Internally it is stored as an unsigned integer from 0 to 65,535, which is why char values can actually participate in arithmetic.

// boolean is the simplest primitive: it holds only true or false, nothing else, and it is the type every condition in an if statement or loop ultimately evaluates to.

public class CharAndBoolean {
    public static void main(String[] args) {
        char initial = 'H';
        char nextLetter = (char) (initial + 1); // I, char arithmetic uses Unicode values

        System.out.println(nextLetter);

        int age = 23;
        boolean isEligible = age >= 18;

        System.out.println(isEligible);

        if (isEligible) {
            System.out.println("Allowed");
        }
    }
}
