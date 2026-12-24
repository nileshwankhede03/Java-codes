// Ternary = "Mujhe decision nahi, decision ki VALUE chahiye."
// Ternary ki biggest power: Ye VALUE return karta hai 
// Ternary: condition ? value1 : value2
// Isliye directly println() ke andar use kar sakte ho.
// System.out.println(age >= 18 ? "Adult" : "Minor");   // Adult

// return ke andar bhi use kar sakte ho
// static String getStatus(int age) {
//     return age >= 18 ? "Adult" : "Minor";
// }

// 5. Field initializer me bhi
// int age = 20;

// String status = age >= 18 ? "Adult" : "Minor";

// NOTE : omplex logic me ternary mat ghusao 😵‍💫
// String result = age >= 18 && hasLicense && hasInsurance
//         ? "Eligible"
//         : age >= 16
//         ? "Learner"
//         : "Not Eligible";

// Technically possible hai, but readability kharab ho rahi hai.
// Aise case me normal if-else better:

// if (age >= 18 && hasLicense && hasInsurance) {
//     result = "Eligible";
// } else if (age >= 16) {
//     result = "Learner";
// } else {
//     result = "Not Eligible";
// }

// Simple choice     → ternary ✅
// Complex decision  → if-else ✅
// Fixed cases       → switch  ✅

public class Ternary {
    public static void main(String[] args) {
        int score = 72;
        String res = (score >= 40) ? "pass" : "fail";
        System.out.println(res); // pass

        int quantity = 3;
        double discount = (quantity >= 10) ? 0.10 : 0.0;
        System.out.println(discount); // 0.0

        // int age = 20;

        // String res = (age >= 18) ? "adult" : "minor";
        // System.out.println(res);

        // String result;

        // if (age >= 18) {
        // result = "Adult";
        // } else {
        // result = "Minor";
        // }

        // Ternary bas iska compact version hai.
        // 4. Sabse important: Sirf ONE side evaluate hoti hai
        // Suppose:
        int x = 10;

        int result = true ? x++ : x--;

        System.out.println(result); // 10
        // Condition: true
        // To Java sirf: x++ execute karega. x-- execute nahi hoga.

        // result = 10
        // x = 11

        int a = 10, b = 25;
        int max = (a > b) ? a : b;
        System.out.println(max); // 25

    }
}

// class PluralLabelExample {
//     static String itemLabel(int itemCount) {
//         return itemCount + " " + (itemCount == 1 ? "item" : "items");
//     }

//     public static void main(String[] args) {
//         System.out.println(itemLabel(1)); // 1 item
//         System.out.println(itemLabel(5)); // 5 items
//     }
// }