class Payment
{
    void pay()
    {
        System.out.println("Payment");
    }
}


class CreditCardPayment 
{
    void pay(){
        System.out.println("Paid using Credit Card");
    }
}

class UpiPayment extends Payment {
    void pay() {
        System.out.println("Paid using UPI");
    }
}

// Now imagine a method that processes any datatype of payment.
class PaymentProcessor 
{
    void process(Payment payment)
    {
        payment.pay();
    }
}


public class TypeCasting1
{
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        // processor.process(new CreditCardPayment());
        processor.process(new UpiPayment());
    }
}