
public class FinallySwallowsExceptionDemo {
    static String risky(){
        try {
            throw new RuntimeException("Something went wrong");
        }finally{
            
        }
    }
    public static void main(String[] args) {
        System.out.println(risky()); // -1, the exception never reaches here
    }
}
