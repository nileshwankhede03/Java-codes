// जेव्हा अनेक case values साठी एकच code execute करायचा असेल, तेव्हा case labels एकाखाली एक लिहून त्यांच्यामध्ये code किंवा break लिहित नाही. शेवटच्या case नंतर shared code लिहितो. त्यामुळे त्या सर्व cases साठी एकच code execute होतो.

// Since Java 7, switch can work with String values. Java matches the actual String content rather than object reference identity, but the comparison is case-sensitive, so "Start" and "start" are completely different values.

public class SwitchDemo {
    public static void main(String[] args) {
        String role = "MANAGER";

        switch (role) {
            case "MANAGER":
            case "ADMIN":
                System.out.println("Management Access");
                break;

            case "EMPLOYEE":
                System.out.println("Employee Access");
                break;
            default:
                System.out.println("Unknown Role");
        }
    }
}
