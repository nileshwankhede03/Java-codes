
interface Drivable {
    void accelerate();

    void brake();

    default void honk() {
        System.out.println("Beep beep!");
    }
}

class Car implements Drivable {
}

public class DrivableDemo {

}
