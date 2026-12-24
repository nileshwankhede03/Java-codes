//लक्षात ठेवा:
// - append() = Add at the End.
// - insert() = Add at a Specific Index.
// - दोन्ही methods त्याच StringBuilder object ला modify करतात आणि तोच object return करतात.

public class Insert {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");

        sb.insert(5, ",");

        System.out.println(sb); // Hello, World, the comma landed right before the space
    }
}
