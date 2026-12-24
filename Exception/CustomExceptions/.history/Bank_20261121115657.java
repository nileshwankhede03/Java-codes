
public class Bank {
    static void withdraw(double balance, double amount){
        if(amount > balance){
            throw new IllegalArgumentException();
        }
    }
    public static void main(String[] args) {

    }
}