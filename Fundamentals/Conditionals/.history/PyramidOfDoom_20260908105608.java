// प्रत्येक nested if ला && मध्ये convert करू नका. जर कोणती condition fail झाली त्यानुसार वेगळा response द्यायचा असेल, तर nested if योग्य आहे, कारण तो प्रत्येक decision स्वतंत्रपणे handle करू देतो.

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

// When Should You Use &&? ✅
// जेव्हा प्रत्येक condition फक्त पुढच्या condition साठी check आहे आणि शेवटी एकच action आहे.
// if (condition1 && condition2 && condition3) {
//     doSomething();
// }
// हे cleaner आणि readable असते.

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
