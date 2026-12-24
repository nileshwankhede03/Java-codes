// 2 ways aahet to create custom Exception
// 1. Checked Exception (by extending Exception class) COMPILE-TIME
// 1. UN-Checked Exception (by extending RuntimeException class) RUNTIME-EXCEPTION

class InsufficientBalanceException extends RuntimeException {
    InstantiationException(String message){
        super();
    }
}

public class CustomThrowDemo {
    public static void main(String[] args) {
        
    }
}
