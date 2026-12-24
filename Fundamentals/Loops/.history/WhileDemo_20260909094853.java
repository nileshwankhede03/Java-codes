public class WhileDemo {
    public static void main(String[] args) {
        // Correct password मिळेपर्यंत user ला password विचारायचा आहे.
        // condition -> True cha v4 kru
        // "admin123" == "admin123" True
        // "nilesh123" == "admin123" False

        String password = "";

        while (!password.equals("admin123")) {
            System.out.println("Enter correct password");

            // Read password again
        }

    }
}
