// ==    Equal to
// !=    Not equal to
// <     Less than
// >     Greater than
// <=    Less than or equal to
// >=    Greater than or equal to

// "Objects.equals() = equals() + null safety."

import java.util.Objects;

import javax.swing.text.html.ObjectView;

public class RelationalOperators {
    public static void main(String[] args) {
        System.out.println(10 == 20);
        System.out.println(10 != 20); // 10 aur 20 different hain? then true
        System.out.println(10 > 20);
        System.out.println(10 < 20);
        System.out.println(10 >= 20);
        System.out.println(10 <= 20);

        // Objects ke saath == ka meaning change ho jata hai.
        // refrences compare hote hai

        // A Safe Pattern for Real Code
        // real Java code often relies on the null-safe helper Objects.equals(a, b),
        // which handles null on either side correctly and falls back to .equals()
        // otherwise.

        String userInput = null;
        String expected = "admin";

        // System.out.println(userInput.equals(expected)); // never use when null to
        // nhitoh java.lang.NullPointerException aayega
        // userInput.equals(expected) would throw NullPointerException here

        System.out.println(Objects.equals(userInput, expected)); // false, no exception
        System.out.println(Objects.equals("admin", "admin")); // true

        // This entire gotcha only applies to objects. For int, double, char, boolean,
        // and the other primitive types, == correctly compares values directly, and
        // there is no .equals() method to call in the first place, since primitives are
        // not objects.

    }
}
