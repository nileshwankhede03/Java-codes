
public class ReturnAndFinallyDemo {
    static String describe(){
        try {
            System.out.println("Inside try");
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    public static void main(String[] args) {
        System.out.println("Result: " + describe());
    }
}
