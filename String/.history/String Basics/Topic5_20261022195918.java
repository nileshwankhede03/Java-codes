/*
थोडक्यात लक्षात ठेवा
कारण	फायदा
Security	तपासलेला String Content नंतर बदलता येत नाही.
Thread Safety	अनेक Threads एकाच String ला Locking शिवाय वाचू शकतात.
String Pool	एकच String Object अनेक ठिकाणी Reuse करता येतो.
*/
public class Topic5 {
    String name;

    public static void main(String[] args) {
        Topic5 obj = new Topic5();

        System.out.println(obj.name); // null

        /*
        
        */
    }
}