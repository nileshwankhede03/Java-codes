public class PasswordScanner {
    public static void main(String[] args) {
        String password = "Passw0rd!";
        int letters = 0, digits = 0, others = 0;

        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                letters++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else {
                others++;
            }
        }

        System.out.println("letters = " + letters + " digits = " + digits + " others = " + others);

        // letters=7 digits=1 others=1

        boolean strongEnough = letters > 0 && digits > 0 && others > 0;
        System.out.println(strongEnough);// true, all three character types are present

    }
}
// toCharArray() is a bridge between String and per-character processing
// It returns a plain char array holding every character in order, ready for an ordinary for-each loop, which is exactly the pattern used whenever logic needs to reason about one character at a time rather than the String as a whole.