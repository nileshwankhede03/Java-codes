public class CheckoutCalculator {
    public static void main(String[] args) {
        double pricePerItem = 249.50;
        int quantity = 3;

        double subtotal = pricePerItem * quantity;

        double taxRate = 0.18; // 18 percent
        double tax = subtotal * taxRate;
        double total = subtotal + tax;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Tax: " + tax);
        System.out.println("Total: " + total);

        int totalCents = (int) Math.round(total * 100);
        int rupees = totalCents / 100;
        int cents = totalCents % 100;
        System.out.println("Amount: " + rupees + " rupees and " + cents + " cents");

    }
}
