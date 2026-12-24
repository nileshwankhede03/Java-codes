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
    /**
     * InnerSwitchOnEnum
     */
    public enum InnerSwitchOnEnum {
    
        
    }
    public static void main(String[] args) {

    }
}