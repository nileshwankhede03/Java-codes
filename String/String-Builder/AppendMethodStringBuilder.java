
public class AppendMethodStringBuilder {
    public static void main(String[] args) {
        // adds content (characters) to the end {ALL DATATYPES}
        // A StringBuilder is a building tool, not a final result. Once the text is
        // fully assembled, calling toString() converts it to a normal String, ready to
        // be returned, logged, or stored.
        StringBuilder sb = new StringBuilder();
        sb.append("Order ").append("A101").append(" processed");
        System.out.println(sb.toString()); // Order A101 processed

        StringBuilder mixed = new StringBuilder();
        mixed.append("Total: ").append(42).append(", Paid: ").append(true);
        System.out.println(mixed); // Total: 42, Paid: true, println calls toString() automatically

    }
}
