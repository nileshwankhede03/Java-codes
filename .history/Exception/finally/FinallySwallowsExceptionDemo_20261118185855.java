
public class FinallySwallowsExceptionDemo {
    static String risky(){
        try {
            
        }finally{
            
        }
    }
    public static void main(String[] args) {
        System.out.println(risky()); // -1, the exception never reaches here
    }
}
