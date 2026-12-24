
public class FinallySwallowsExceptionDemo {
    public static void main(String[] args) {
        System.out.println(risky()); // -1, the exception never reaches here
    }
}
