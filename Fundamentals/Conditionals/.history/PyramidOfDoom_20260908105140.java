// && मध्ये safe / required condition नेहमी आधी लिहा.
// Three Nested Conditions Example 🪆

// Nested version:

// if (isLoggedIn) {

//     if (isVerified) {

//         if (hasPermission) {
//             System.out.println("Access Granted");
//         }

//     }

// }

// Flattened version:
// if (isLoggedIn && isVerified && hasPermission) {
//     System.out.println("Access Granted");

public class PyramidOfDoom {
    static void processOrder(boolean loggedIn, boolean itemInStock, boolean paymentValid, boolean addressValid) {
        if (loggedIn) {
            if (itemInStock) {
                if (paymentValid) {
                    if (addressValid) {
                        System.out.println("Order placed");
                    } else {
                        System.out.println("Invalid address");
                    }
                } else {
                    System.out.println("Payment failed");
                }
            } else {
                System.out.println("Out of stock");
            }
        } else {
            System.out.println("Please log in");
        }
    }

    public static void main(String[] args) {
        processOrder(false, false, false, false);
    }
}
