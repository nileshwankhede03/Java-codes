
public class Topic8 {
    public static void main(String[] args) {
        String name = "   bob   ";

        name.trim(); // BUGGY: return value discarded, name is still " bob " afterward
        System.out.println("[" + name + "]"); // [ bob ], unchanged, whitespace still there

        String trimmed = name.trim(); // CORRECT: capture the new object
        System.out.println("[" + trimmed + "]"); // [bob]
    }
}
