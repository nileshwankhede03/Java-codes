
public class ReturnInFinallyAntiPattern {
    static String risky(){
        
    }
    public static void main(String[] args) {
        System.out.println(risky()); // from finally, not "from try"
    }
}
