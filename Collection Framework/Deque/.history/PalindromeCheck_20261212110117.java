import java.util.ArrayDeque;
import java.util.Deque;

public class PalindromeCheck {
    public static void main(String[] args) {
        // System.out.println(isPalindrome("racecar")); // true
        System.out.println(isPalindrome("hello")); // false
    }

    static boolean isPalindrome(String text) {
        Deque<Character> chars = new ArrayDeque<>();

        for (char c : text.toCharArray()) {
            chars.addLast(c);
        }

        while (chars.size() > 1) {
            if (!(chars.pollFirst().equals(chars.pollLast()))) {
                return false;
            }
        }
        return true;
    }
}
