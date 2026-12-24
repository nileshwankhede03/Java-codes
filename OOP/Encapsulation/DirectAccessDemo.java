class BankAccount {
    public double balance; // public field, no protection at all
}

public class DirectAccessDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.balance = -500; // compiles and runs fine, nothing stops this
        System.out.println(account.balance);
    }
}