// Format specifier मध्ये % नंतर number लिहिल्यास तो minimum field width सेट करतो.
// 👉 म्हणजे output मध्ये त्या value साठी कमीत कमी किती characters ची जागा ठेवायची ते आपण ठरवतो.
// Default: Right Alignment
// By default, value right aligned असते आणि left side ला spaces add होतात.

// Important Difference 🧠
// The dot precision syntax (. + number) is the same, but its meaning depends on the conversion letter.
// %.2f → Decimal digits control + Rounding
// %.3s → Maximum characters + Truncation

public class FormattedInput {
    // Easy Formula 🧠
    // %10d → Right Align
    // %-10d → Left Align
    public static void main(String[] args) {
        System.out.printf("|%7d|%n", 121);
        // | 121|
        // इथे 10 म्हणजे value साठी minimum 10 characters ची जागा.
        // 123 हे 3 characters आहे, त्यामुळे बाकीच्या 7 जागा spaces ने भरल्या जातात.

        // Left Alignment using -
        // जर % नंतर - वापरला, तर value left aligned होते आणि spaces right side ला
        // जातात.

        System.out.printf("|%-10d|%n", 123);
        // |123 |

        System.out.printf("[%10s]%n", "Java"); // right aligned, 6 leading spaces
        System.out.printf("[%-10s]%n", "Java"); // left aligned, 6 trailing spaces

        double PI = 3.14159;
        System.out.printf("%.2f%n", PI);
        System.out.printf("%.4f%n", PI);

        String name = "Nilesh";
        System.out.printf("%.3s%n", name); // Nil

        System.out.printf("%10.3f%n", PI); // | 3.142 Same for right

        double firstPrice = 5.0;
        double secondPrice = 129.99;
        double thirdPrice = 3.5;

        System.out.printf("%8.2f%n", firstPrice);
        System.out.printf("%8.2f%n", secondPrice);
        System.out.printf("%8.2f%n", thirdPrice);
        // Output:
        // 5.00
        // 129.99
        // 3.50

    }
}

// Width and Precision दोन्ही एकाच format specifier मध्ये combine करू शकतो.
// Syntax:
// %width.precision conversionLetter