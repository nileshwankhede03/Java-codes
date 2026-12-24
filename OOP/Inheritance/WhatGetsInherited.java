
class Vehicle {
    public String brand;
    protected int topSpeed;
    private String vin;

    protected int getTopSpeed() {
        return topSpeed;
    }
}

class Car extends Vehicle {
    void printInfo() {
        System.out.println(brand); // fine, public member is inherited
        System.out.println(topSpeed); // fine, protected member is inherited
        // System.out.println(vin); // will not compile, vin is private
        System.out.println(getTopSpeed()); // fine, inherited protected method
    }
}

/*
 * लक्षात ठेवा:
 * - public → Inherit होतो आणि Direct Access करता येतो.
 * - protected → Inherit होतो आणि Direct Access करता येतो.
 * - private → Subclass Object मध्ये अस्तित्वात असतो, पण Direct Access करता येत
 * नाही.
 * - Private Members Access करण्यासाठी Superclass चे Public किंवा Protected
 * Methods वापरता येतात.
 * थोडक्यात: Inheritance मुळे Private Data चा Direct Access मिळत नाही.
 * Encapsulation चे नियम Inheritance मध्ये सुद्धा लागू राहतात.
 */