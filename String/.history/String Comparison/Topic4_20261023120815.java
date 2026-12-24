//  compareTo(): Lexicographic Ordering

// .compareTo(other) returns an int describing the relative order of two Strings: a negative number if this String comes before other, zero if the two are equal, and a positive number if this String comes after other. Ordering is lexicographic, based directly on the numeric character codes, effectively dictionary order for ordinary text.

// The exact magnitude of the returned number is the difference between the character codes at the first position the two Strings disagree, or the difference in length when one String is a prefix of the other. Most code only ever checks the sign, negative, zero, or positive, not the exact number. A case insensitive version, compareToIgnoreCase(), also exists.

public class Topic4 {
    public static void main(String[] args) {
        System.out.println("apple".compareTo("banana"));
        // negative, apple comes first

        
    }
}