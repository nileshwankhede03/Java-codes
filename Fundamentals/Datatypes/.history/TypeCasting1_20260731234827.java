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

public class TypeCasting1
{
    public static void main(String[] args) {
        
    }
}