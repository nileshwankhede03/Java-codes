import java.util.*;

public class RealLife {
    public static void main(String[] args) {
        List<String> items = List.of("Laptop", "Mouse", "Keyboard");
        String itemLine = String.join(", ", items);

        String receipt = """
                    RECEIPT
                    %s
                    Items : %s
                    Total : $%.2f
                """.formatted("=".repeat(20), itemLine, 1499.97);

        System.out.println(receipt);

    // RECEIPT
    // ====================
    // Items : Laptop, Mouse, Keyboard
    // Total : $1499.97

    }
}
