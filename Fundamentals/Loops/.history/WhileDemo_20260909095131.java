public class WhileDemo {
    public static void main(String[] args) {
        /*
         * 
         * Correct password मिळेपर्यंत loop चालू ठेवायचा आहे.
         * 
         * Step 1: आपल्याला कोणता password check करायचा?
         * Correct password = "admin123"
         * 
         * Step 2: User चा password correct आहे का?
         * password.equals("admin123")
         * 
         * "admin123".equals("admin123") → true
         * "nilesh123".equals("admin123") → false
         * 
         * पण आपल्याला loop कधी चालवायचा आहे?
         * जेव्हा password WRONG असेल तेव्हा.
         * 
         * 
         * त्यामुळे condition चे उलट करायचे.
         * ! म्हणजे NOT
         */

        String password = "nilesh123";

        while (!password.equals("admin123")) {

            System.out.println("Wrong password");

        }

    }
}
