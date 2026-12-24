class Payment {
    void pay() {
        System.out.println("Payment");
    }
}

class CreditCardPayment extends Payment {
    void pay() {
        System.out.println("Paid using Credit Card");
    }
}

class UpiPayment extends Payment {
    void pay() {
        System.out.println("Paid using UPI");
    }
}

// Now imagine a method that processes any datatype of payment.
class PaymentProcessor {
    void process(Payment payment) {
        payment.pay();
    }
}

public class TypeCasting1 {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new CreditCardPayment());
        // processor.process(new UpiPayment());
    }
}
/*
 * 
 * What's happening?
 * When you write:
 * 
 * processor.process(new CreditCardPayment());
 * 
 * Java is doing upcasting automatically.
 * 
 * CreditCardPayment → Payment
 * 
 * The method accepts a Payment, but you pass a CreditCardPayment. Since every
 * CreditCardPayment is a Payment, Java allows it.
 * 
 * Why is this useful?
 * 
 * Without upcasting, you'd need separate methods:
 * 
 * processCreditCardPayment(CreditCardPayment p)
 * processUpiPayment(UpiPayment p)
 * processCashPayment(CashPayment p)
 * 
 * With upcasting, one method handles them all. This is a core idea behind
 * polymorphism.
 * 
 */