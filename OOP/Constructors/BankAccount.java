class BankAccount {
    String accountHolder;
    double balance;

    BankAccount() {
        this("Unknown", 0.0);
    }

    BankAccount(String accountHolder) {
        this(accountHolder, 0.0);
    }

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount("Rahul");
        BankAccount b3 = new BankAccount("Amit", 5000);

        b1.display();
        b2.display();
        b3.display();
    }
}

// this() la internally 3rd parameterized constructor samaj