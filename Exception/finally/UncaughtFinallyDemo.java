public class UncaughtFinallyDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try");
            int result = 10 / 0;
        } finally {
            System.out.println("Inside finally, runs before the exception propagates");
        }
    }
}
// Inside try
// Inside finally, runs before the exception propagates
// Exception in thread "main" java.lang.ArithmeticException: / by zero

// Code चे स्पष्टीकरण
// 1. Inside try: सर्वप्रथम try Block Execute होतो आणि "Inside try" Print होते.
// 2. Exception Occurs: 10 / 0 केल्यामुळे ArithmeticException निर्माण होते.
// 3. Inside finally: कोणताही catch Block नसतानाही finally Block Execute होतो आणि "Inside finally..." Print होते.
// 4. Exception Propagation: finally Execute झाल्यानंतर ती ArithmeticException पुढे Propagate होते आणि Program Terminate होतो.
// Key Takeaway
// finally Block Exception ला Handle किंवा Remove करत नाही. तो फक्त Exception पुढे Propagate होण्यापूर्वी स्वतःचा Code Execute करण्याची संधी देतो.