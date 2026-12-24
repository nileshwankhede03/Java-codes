// && vs Nested if 📌
// Use && when only final action matters
// if (hasTicket && hasId) {
//     System.out.println("Entry allowed");
// }

// Use Nested if when each level has its own work
// if (hasTicket) {
//     System.out.println("Ticket verified");
//     if (hasId) {
//         System.out.println("Entry allowed");
//     }
// }

// इथे flatten करणे योग्य नाही कारण:
// hasTicket → Do some work
//         ↓
// hasId → Do more work
// दोन्ही levels ला independent behavior आहे.

public class NestedDemo {
    // Nested if तेव्हा वापरा जेव्हा दुसरी condition check करण्यासाठी पहिली
    // condition true असणे आवश्यक आहे. जर सर्व conditions true झाल्यावर फक्त एकच
    // final action करायचा असेल, तर && वापरून code flatter आणि readable बनवू शकतो.

    public static void main(String[] args) {
        boolean hasTicket = true;
        boolean hasId = true;

        if (hasTicket && hasId) {
            System.out.println("Entry allowed");
        }

        // Use Nested if when each level has its own work
        if (hasTicket) {
            System.out.println("Ticket verified");
            if (hasId) {
                System.out.println("Entry allowed");
            }
        }

        int age = 25;
        double income = 45000;

        // age + income (2 ways 1.Nested If and 2. flatten if conditions)
        if (age >= 18) {
            if (income >= 20000) {
                System.out.println("Eligible for the loan");
            }
        }

        // flatten if conditions
        if (age >= 18 && income >= 20000) {
            System.out.println("Eligible for the loan");
        }
    }
}
