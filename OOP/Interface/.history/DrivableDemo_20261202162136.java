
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

    }

    @Override
    public void brake() {

    }
}

class Motorcycle implements Drivable {
    @Override
    public void accelerate() {

    }

    @Override
    public void brake() {
        System.out.println("Motorcycle braking with a hand lever.");

    }
}

public class DrivableDemo {

}
