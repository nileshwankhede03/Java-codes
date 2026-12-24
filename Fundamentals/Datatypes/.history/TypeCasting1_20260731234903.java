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
/**
 * InnerTypeCasting1
 */
public class InnerTypeCasting1 {

    
}


public class TypeCasting1
{
    public static void main(String[] args) {
        
    }
}