
interface Drivable {
    void accelerate();

    void brake();

    default void honk() {
        System.out.println("Beep beep!");
    }
}

class Car implements Drivable {
    @Override
    public void accelerate() {
        System.out.println("Car accelerating smoothly.");
    }

    @Override
    public void brake() {
        System.out.println("Car braking with disc brakes.");
    }
}

class Motorcycle implements Drivable {
    @Override
    public void accelerate() {
        System.out.println("Motorcycle accelerating quickly.");
    }

    @Override
    public void brake() {
        System.out.println("Motorcycle braking with a hand lever.");
    }
}

public class DrivableDemo {
    public static void main(String[] args) {
        Drivable[] vehicles = { new Car(), new Motorcycle() };

        for (Drivable drivable : vehicles) {
            drivable.accelerate();
            drivable.brake();
            drivable.honk();
        }
    }
}
