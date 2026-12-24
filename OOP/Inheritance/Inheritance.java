class Vehicle {
    String brand;

    void honk() {
        System.out.println("Beep beep");
    }
}

class Car extends Vehicle {
    int numberOfDoors;
    // Car automatically has brand and honk() from Vehicle,
    // and adds numberOfDoors on top.
}