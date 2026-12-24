class Car {
    String make;
    String model;
    int speed;

    void accelerate(int amount) {
        speed = speed + amount;
    }

    void brake(int amount) {
        speed = speed - amount;
        if (speed < 0) {
            speed = 0;
        }
    }

    void displayInfo() {
        System.out.println(make + " " + model + " at " + speed + " km/h");
    }

    public static void main(String[] args) {
        Car myCar = new Car();

        // Step 1: new Car() allocates memory for a fresh Car object.
        // Step 2: the Car constructor runs and sets up that object.
        // Step 3: a reference to the object is returned.
        // Step 4: that reference is stored in the variable myCar.

        // myCar is now a real object: an instance of the Car class,
        // occupying memory, ready to hold actual values.
    }
}

// This declaration alone creates no car. It only defines what
// fields every future Car object will have.

// Fields आणि Methods मधील फरक
// मुद्दा Field Method
// काय दर्शवते? Object ची State म्हणजेच त्याच्याकडे असलेला Data Object चे
// Behavior म्हणजेच तो करू शकणारी कामे
// दुसरे नाव Instance Variable किंवा Attribute Class शी संबंधित Function
// Car चे उदाहरण. make, model, speed accelerate, brake, displayInfo