import java.math.BigDecimal;

public class DemoBigDecimal {
    public static void main(String[] args) {
        BigDecimal value1 = new BigDecimal("10.10");
        BigDecimal value2 = new BigDecimal("20.20");

        BigDecimal total = value1.add(value2);

        

        System.out.println(total);

    }
}