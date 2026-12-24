
interface Car {
    void start();
}

class BMW implements Car {
    public void start() {
        System.out.println("BMW Started...");
    }
}

class TATA implements Car {
    public void start() {
        System.out.println("TATA Started...");
    }
}

class Mercedes implements Car {
    public void start() {
        System.out.println("Mercedes Started...");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Car obj = new TATA(); // reference variable of interface -> obj.  
        obj.start();

        // List<String> list = new ArrayList<>();
    }
}
