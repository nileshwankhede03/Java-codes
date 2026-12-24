// Rule 
// Header आणि data rows साठी column width same असली पाहिजे.

// Same Column
//     ↓
// Same Width
//     ↓
// Header + Data Aligned
public class FormattedTable {
    public static void main(String[] args) {
        System.out.printf("%-12s%6s%10s%n", "Product", "Qty", "Price");
        System.out.printf("%-12s%6d%10.2f%n", "Notebook", 3, 5.00);
        System.out.printf("%-12s%6d%10.2f%n", "Pen", 12, 1.25);
        System.out.printf("%-12s%6d%10.2f%n", "Backpack", 1, 45.99);

        System.out.println("-----------------------------------------------------");

        System.out.printf("%-10s%-5s%n", "Product", "Qty");
        System.out.printf("%-10s%-5d%n", "Pen", 67);
        System.out.printf("%-10s%-5d%n", "Notebook", 89);
        System.out.printf("%-10s%-5d%n", "Backapck", 678);

        System.out.printf("%f", 5.1); // 5.100000
        // Assuming %f always shows two decimals: without an explicit precision, %f shows six decimal digits by default, not two.
    }
}
