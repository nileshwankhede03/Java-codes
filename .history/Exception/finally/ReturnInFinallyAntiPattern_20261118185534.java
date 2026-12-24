
public class ReturnInFinallyAntiPattern {
    static String risky(){
        try
    }
    public static void main(String[] args) {
        System.out.println(risky()); // from finally, not "from try"
    }
}
