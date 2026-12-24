// Format specifier मध्ये % नंतर number लिहिल्यास तो minimum field width सेट करतो.
// 👉 म्हणजे output मध्ये त्या value साठी कमीत कमी किती characters ची जागा ठेवायची ते आपण ठरवतो.
// Default: Right Alignment
// By default, value right aligned असते आणि left side ला spaces add होतात.

public class FormattedInput {
    public static void main(String[] args) {
        System.out.printf("|%7d|%n", 121);
        // |    121|
        // 
    }
}