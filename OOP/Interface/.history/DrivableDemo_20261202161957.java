
interface Drivable {
    void accelerate();

    void brake();

    default void honk() {
        System.out.println("Beep beep!");
    }
}


public class DrivableDemo {

}
