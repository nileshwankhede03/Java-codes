// Final Cheat Sheet 📌
// | Feature       | `else if` Ladder             | Nested `if`                                     |
// | ------------- | ---------------------------- | ----------------------------------------------- |
// | Purpose       | Multiple alternatives        | Multiple independent conditions                 |
// | Main question | Which case matches?          | Do all required conditions hold?                |
// | Execution     | First `true` wins            | Inner condition checked only after outer passes |
// | Typical use   | Grades, ranges, menu options | Login + permission, ticket + ID                 |
// | Conditions    | Usually alternatives         | Usually combined requirements                   |

// एका value साठी अनेक alternatives मधून एक case निवडायचा असेल तर else if ladder वापरा. Multiple independent conditions एकामागोमाग check करून सर्व आवश्यक conditions true आहेत का हे पाहायचे असेल तर nested if वापरा.

// Nested if
// Question असा असतो:
// Does condition 1 hold, and if yes, does condition 2 also hold?

// Important: Nested if Can Often Become &&

public class NestedIf {
    public static void main(String[] args) {
        boolean hasTicket = true;
        boolean hasId = true;

        if (hasTicket) {
            if (hasId) {
                System.out.println("Entry Allow");
            }
        }

        // कधी कधी असे लिहू शकतो:
        if (hasTicket && hasId) {
            System.out.println("Entry allowed && ");
        }

        // दोन्हीचा basic logic समान आहे:

        // hasTicket = true
        // AND
        // hasId = true
        // ↓
        // Entry allowed

    }
}

// 2️⃣ Nested if — Multiple Independent Conditions 🪆
// Nested if म्हणजे एका if च्या body मध्ये दुसरा if.
// Example:

// if (condition1) {
// if (condition2) {
// Code
// }
// }

// याचा अर्थ:
// पहिली condition true झाली तरच दुसरी condition check करा.

// Real-Life Example 🎟️
// समजा movie entry साठी:
// Ticket असणे आवश्यक आहे.
// ID असणे आवश्यक आहे.

// दोन्ही conditions independent आहेत.

// boolean hasTicket = true;
// boolean hasId = true;

// if (hasTicket) {

// if (hasId) {
// System.out.println("Entry allowed");
// }
// }

// Flow:

// Has Ticket?
// │
// ├── No → Stop
// │
// └── Yes
// ↓
// Has ID?
// │
// ├── No → Stop
// │
// └── Yes
// ↓
// Entry Allowed

// इथे दोन्ही conditions true असणे आवश्यक आहे.