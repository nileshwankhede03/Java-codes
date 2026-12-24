// %1$s → पहिला Argument दर्शवतो.
// %2$s → दुसरा Argument दर्शवतो.
// %3$s → तिसरा Argument दर्शवतो.

public class StringFormatMethod {
    public static void main(String[] args) {
        // String.format(pattern, args) returns new String
        // percent-d for integers, percent-s for text, percent-f for decimals, width and
        // precision numbers, flags like the minus sign for left-justify.

        // Order A101 Qty: 5 Price: $ 19.99
        String order = String.format("Order %-10s Qty: %3d Price: $%6.2f", "A101", 5, 19.99);
        System.out.println(order);

        // Reuse the same argument at more than one position with an argument index
        String greeting = String.format("%1$s, welcome back %1$s!", "Maria");
        System.out.println(greeting); // Maria, welcome back Maria!

        String price = String.format(java.util.Locale.GERMANY, "%,.2f", 1234567.891);
        System.out.println(price); // 1.234.567,89, grouping dots and a decimal comma

    }
}
