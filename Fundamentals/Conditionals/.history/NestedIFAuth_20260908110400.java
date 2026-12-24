// Main Benefit 🧠

// Guard clauses:
// प्रत्येक failure case clearly दाखवतात
// Deep nesting कमी करतात
// Code flatter बनवतात
// Readability improve करतात
// प्रत्येक failure ला वेगळा response देता येतो

// Nested if वाढवण्याऐवजी प्रत्येक failure condition आधी check करा आणि fail झाल्यास लगेच return करा. त्यामुळे प्रत्येक case वेगळा handle होतो आणि success logic शेवटी simple व flat राहतो.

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

    // if(!usernameExists)
    // {
    //     System.out.println("Username not found");
    //     return;
    // }

    // if(!passwordCorrect)
    // {
    //     System.out.println("Incorrect Password");
    //     return;
    // }

    // System.out.println("Login Successful");

}
