
public class SystemExitDemo {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try, about to exit");
            System.exit(0);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
