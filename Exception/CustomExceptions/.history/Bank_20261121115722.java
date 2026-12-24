
public class Bank {
    static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
    }
}

// A caller catching this only gets a message string, with no
// structured way to read the requested amount or the available balance.