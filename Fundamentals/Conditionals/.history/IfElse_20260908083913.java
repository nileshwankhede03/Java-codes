public class IfElse {
    public static void checkAge(int age){
        if(age < 18){
            System.out.println("Not Eligible");
            return 
        }
    }
    public static void main(String[] args) {
        checkAge(23);
    }
}
