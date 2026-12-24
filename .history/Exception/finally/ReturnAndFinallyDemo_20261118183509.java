
public class ReturnAndFinallyDemo {
    static String describe() {
        try {
            System.out.println("Inside try");
            return "from try block";
        } finally {
            System.out.println("Inside finally, runs before the method actually returns");
        }
    }

    public static void main(String[] args) {
        System.out.println("Result: " + describe());
    }
}

// Inside try
// Inside finally, runs before the method actually returns
// Result: from try block

