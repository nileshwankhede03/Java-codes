class Vehicle {
    String brand;
    int topSpeed;

    Vehicle(String brand, int topSpeed) {
        this.brand = brand;
        this.topSpeed = topSpeed;
    }

    void honk() {
        System.out.println("Beep beep");
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int topSpeed, int numberOfDoors) {
        super(brand, topSpeed);
        this.numberOfDoors = numberOfDoors;
    }

    void openTrunk() {
        System.out.println(brand + " trunk is now open");
    }
}

class CarDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180, 4);
        car.honk(); // inherited from Vehicle
        car.openTrunk(); // defined directly on Car
        System.out.println(car.brand + " tops out at " + car.topSpeed);
    }
}