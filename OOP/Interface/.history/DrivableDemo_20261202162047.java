
interface Drivable {
    void accelerate();

    void brake();

    default void honk() {
        System.out.println("Beep beep!");
    }
}

class Car implements Drivable {
    @Override 
    public void accelerate(){
        
    }
}

class Motorcycle implements Drivable{

}

public class DrivableDemo {

}
