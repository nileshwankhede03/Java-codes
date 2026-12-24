// args
//  ↓
// Always a valid String array
//  ↓
// Never null
//  ↓
// Can be empty
//  ↓
// Check args.length
//  ↓
// Validate values
//  ↓
// Convert String → Number if needed

public class TempConverter {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java TempConverter <amount> <toCelsius|toFahrenheit>");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Error: " + args[0] + " is not a valid number");
            return;
        }

        String direction = args[1];
        double result;
        if (direction.equals("toCelsius")) {
            result = (amount - 32) * 5 / 9;
        } else if (direction.equals("toFahrenheit")) {
            result = amount * 9 / 5 + 32;
        } else {
            System.out.println("Error: unknown direction " + direction);
            return;
        }

        System.out.printf("Result: %.2f%n", result);
    }
}
