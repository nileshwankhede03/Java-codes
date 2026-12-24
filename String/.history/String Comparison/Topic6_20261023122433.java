//  Compile Time Concatenation Still Pools, Runtime Concatenation Does Not
// The pool trap goes one level deeper. Concatenating two string literals with + is evaluated by the compiler itself when both sides are constants, producing one folded literal that is pooled exactly like any other literal. But the moment a variable is involved in the concatenation, the + has to run at execution time instead, building a brand new object that is never added to the pool.

public class Topic6 {
    public static void main(String[] args) {
        String a = "hello";
        String b = "hel" + "lo"; // both sides are constants, folded at compile time into "hello"
        System.out.println(a == b); // true, same pooled object

        String suffix = "lo";
        String c = "hel" + suffix; // suffix is a variable, this runs at runtime
        System.out.println(a == c); // false, c is a fresh, unpooled object
        System.out.println(a.equals(c)); // true, the content is still identical
    }
}