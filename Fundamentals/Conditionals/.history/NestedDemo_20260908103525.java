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
    public static void main(String[] args) {
        
    }
}
