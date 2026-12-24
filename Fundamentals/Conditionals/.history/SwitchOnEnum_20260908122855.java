// Important Rule 🔥
// Inside an enum switch, case labels मध्ये फक्त constant name लिहायचे.
// Correct
// switch (day) {
//     case MONDAY:
//         System.out.println("Monday");
//         break;
// }

// ❌ Incorrect:

// switch (day) {
//     case Day.MONDAY:  // ❌ Compile-time error
//         System.out.println("Monday");
//         break;
// }

// Why Day.MONDAY Is Not Used? 🤔
// कारण Java ला switch value वरून type आधीच माहित आहे.

public class SwitchOnEnum {
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    };

    public static void main(String[] args) {
        Day today = Day.SATURDAY;

        System.out.println(today);

        switch (today) {
            case SATURDAY:
            case SATURDAY:
                System.out.println("Weekend");
                break;

            default:
                System.out.println("WeekDay");
        }
    }
}