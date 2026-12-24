/*
प्रत्येक subclass च्या constructor ने स्वतःचे initialization logic चालवण्यापूर्वी superclass चा भाग initialize करणे आवश्यक असते.

Java मध्ये हे करण्यासाठी super(...) वापरले जाते. हे superclass च्या constructor ला call करते.
- जर आपण subclass च्या constructor मध्ये super(...) स्पष्टपणे लिहिले, तर ते constructor मधील सर्वात पहिले statement असले पाहिजे.
- जर आपण super(...) लिहिले नाही, तर Java आपोआप superclass च्या no-argument constructor ला call करते.
*/

class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("Vehicle constructor: " + brand);
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int numberOfDoors) {
        super(brand); // must be the first statement
        this.numberOfDoors = numberOfDoors;
        System.out.println("Car constructor: " + numberOfDoors + " doors");
    }
}

public class SuperDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 4);
    }
}

// लक्षात ठेवा: Constructor chaining मध्ये नेहमी आधी superclass चा constructor
// execute होतो आणि त्यानंतर subclass चा constructor execute होतो.