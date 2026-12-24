// Main Benefit 🧠

// Guard clauses:

// प्रत्येक failure case clearly दाखवतात
// Deep nesting कमी करतात
// Code flatter बनवतात
// Readability improve करतात
// प्रत्येक failure ला वेगळा response देता येतो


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
