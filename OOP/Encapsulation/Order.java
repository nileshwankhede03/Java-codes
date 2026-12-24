public class Order {
    private final String orderId;

    public Order(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
    // No setOrderId method exists: orderId is readable but never
    // changeable from outside the class once the object is created

    public static void main(String[] args) {
        Order order = new Order("A101");

        System.out.println(order.getOrderId()); // A101
    }
}

/*
 * 1. Read-Only Property
 * 
 * जेव्हा आपण एखाद्या Variable साठी फक्त Getter Method देतो आणि Setter Method
 * देत नाही, तेव्हा त्या Variable ला बाहेरील Code मधून फक्त Read करता येते,
 * Modify करता येत नाही.
 * 
 * अशा Properties साठी आपण अनेकदा private final Variable वापरतो आणि त्याची Value
 * Constructor मध्ये Initialize करतो.
 * 
 * 2. Write-Only Property
 * 
 * जेव्हा आपण एखाद्या Variable साठी फक्त Setter Method देतो आणि Getter Method
 * देत नाही, तेव्हा बाहेरील Code त्या Variable ची Value Set करू शकतो, पण
 * Directly Read करू शकत नाही.
 */