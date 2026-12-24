// 2 ways aahet to create custom Exception
// 1. Checked Exception (by extending Exception class) COMPILE-TIME
// 1. UN-Checked Exception (by extending RuntimeException class) RUNTIME-EXCEPTION

// steps
// 1. make a class and inherit to the Exception or RuntimeException class
// 2. make a parameterised constructor
// 3. pass a String parameter to super(String msg) in constructor

class InsufficientBalanceException extends RuntimeException {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class CustomThrowDemo {
    static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new InsufficientBalanceException("Cannot withdraw " + amount + ", balance is only " + balance);
        }

        System.out.println("withdraw : " + amount);
    }

    public static void main(String[] args) {
        withdraw(100.0, 250.0);
    }
}

// throw new IllegalStateException("Order already shipped"); // valid, a real Throwable instance

// // throw "Order already shipped"; // does not compile, a String is not a Throwable
// // throw IllegalStateException.class; // does not compile, a Class object is not a Throwable