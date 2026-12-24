
public class MethodOfCharacter {
    public static void main(String[] args) {
        boolean result = Character.isDigit('7'); // true
        System.out.println(result);

        System.out.println(Character.isLetter('7')); // false
        System.out.println(Character.isLetter('A')); // true
        System.out.println(Character.isUpperCase('Q')); // true
        System.out.println(Character.isUpperCase('q')); // false
        System.out.println(Character.isWhitespace(' ')); // true
        System.out.println(Character.isLetterOrDigit('-')); // false, an underscore is neither
    }
}
