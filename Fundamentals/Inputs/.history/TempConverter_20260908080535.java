public class TempConverter {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java TempConverter <amount> <toCelsius|toFahrenheit>");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(null)
        } catch (NumberFormatException e) {
            System.out.println("Error: " + args[0] + " is not a valid number");
            return;
        }
    }
}
