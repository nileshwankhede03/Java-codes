import java.util.List;
// Method	Comparison
// String.equals()	                        String चा content compare करते
// StringBuilder.equals()	                Object reference compare करते
// StringBuilder.toString().equals()	    Content compare करते
// String.contentEquals()	                String आणि StringBuilder चा content compare करते

public class RealLife {
    public static void main(String[] args) {
        // String role = "admin";
        // boolean result = role.contentEquals(new StringBuilder("admin"));
        // System.out.println(result);

        List<String> orderIds = List.of("A101", "A102", "A103");

        StringBuilder report = new StringBuilder("Order Report:\n");

        for (String id : orderIds) {
            report.append("- Order ").append(id).append(" processed\n");
        }

        String finalReport = report.toString();
        System.out.println(finalReport);

        // Order Report:
        // - Order A101 processed
        // - Order A102 processed
        // - Order A103 processed
    }
}
