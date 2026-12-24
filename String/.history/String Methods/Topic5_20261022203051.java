
/*
Changing Case: toUpperCase() and toLowerCase()

toUpperCase() and toLowerCase() return a brand new String with every letter converted, they never modify the original, since String is immutable, a fact covered in full in a later topic in this module.

Both methods have a Locale sensitive side to them. The no argument versions use the JVM's default locale, which is usually fine, but can occasionally produce surprising results, the classic example is the Turkish locale, where the uppercase form of a lowercase i is not the plain letter I most developers expect. Passing Locale.ROOT explicitly avoids any locale dependent surprises when converting things like codes or identifiers rather than natural language text.

Reserve the plain, locale sensitive toUpperCase() and toLowerCase() for genuinely user facing natural language text. For internal identifiers, status codes, or anything compared programmatically, toUpperCase(Locale.ROOT) avoids locale-specific surprises entirely.
*/

import java.util.Locale;

public class Topic4 {
    public static void main(String[] args) {
        String name = "Riya";
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        // Locale independent conversion for things like status codes, not natural text
        String code = "success".toUpperCase(Locale.ROOT);
        System.out.println(code);
    }
}