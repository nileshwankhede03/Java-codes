
public class NestedIFAuth {
    public static void login(boolean usernameExists, boolean passwordCorrect) {

        if (usernameExists) {

            if (passwordCorrect) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Incorrect Password");
            }

        } else {
            System.out.println("Username Not Found");
        }
    }

    // above can be written with Guard Clause Version 🛡️ 

}
