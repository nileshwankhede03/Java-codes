// IMP Note 
// More specific conditions first, more general conditions later.
// Strictest → Loosest 📌

// Threshold example:

// score >= 90  → Most strict / narrow
// score >= 80
// score >= 70
// score >= 60  → Most loose / broad
public class FirstMatchWinsExample {
    static boolean checkA() {
        System.out.println("checking A");
        return true;
    }

    static boolean checkB() {
        System.out.println("checking B");
        return true;
    }

    public static void main(String[] args) {
        if (checkA()) {
            System.out.println("branch A ran");
        } else if (checkB()) {
            System.out.println("branch B ran");
        }
        // checkB is never called and its message never prints,
        // because checkA already matched first

        // here else is optional in ladder bhai
    }
}
