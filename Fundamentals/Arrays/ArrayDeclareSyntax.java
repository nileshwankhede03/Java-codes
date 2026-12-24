
public class ArrayDeclareSyntax {
    public static void main(String[] args) {
        int[] numbers; // preferred: bracket attaches to the type
        int numbers2[]; // legal, C-style, discouraged in Java. legal but avoid it.
    }
}

// With int[] a, b; both a and b are arrays.
// With the C-style int a[], b; only a is an array, b is an ordinary int. This inconsistency is one more reason the community has standardized on attaching the brackets to the type.