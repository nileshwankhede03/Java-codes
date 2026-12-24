public class CharIsANumber {
    public static void main(String[] args) {
        char small = 'a';
        char capital = 'A';

        int diffn = small - capital; // 32
        System.out.println(diffn);

        char a = 'A';
        int nextCode = a + 1; // 66, computed as plain int arithmetic
        char next = (char) (a + 1); // B, cast back down to char explicitly

        char letter = 'A';
        letter++;
        System.out.println(letter); // B

        // manually
        char character = 'n';
        char uppercase = (char) (character - 32);
        System.out.println(uppercase); // N
        // Character.toLowerCase() should still be preferred in real code, this is just
        // what it is doing internally.

        char direct = 66; // legal without a cast: 66 is a compile time constant that fits inside char's
                          // range
        System.out.println(direct);

        char lower = 'a';
        char upper = Character.toLowerCase(lower);
        System.out.println(upper);

        System.out.println(Character.toLowerCase('X'));
    }
}
