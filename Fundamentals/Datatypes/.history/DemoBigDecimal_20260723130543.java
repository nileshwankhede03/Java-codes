import java.math.BigDecimal;

public class DemoBigDecimal {
    public static void main(String[] args) {
        BigDecimal value1 = new BigDecimal("10.10");
        BigDecimal value2 = new BigDecimal("20.20");

        BigDecimal total = value1.add(value2);

        // double price1 = 10.10;
        // double price2 = 20.20;

        // double total = price1 + price2; // 30.299999999999997

        System.out.println(total); // 30.30

    }
}