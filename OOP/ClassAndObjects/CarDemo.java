public class CarDemo {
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
        CarDemo car1 = new CarDemo();
        car1.make = "Toyota";
        car1.speed = 0;

        CarDemo car2 = new CarDemo();
        car2.make = "Honda";
        car2.speed = 60;

        car1.accelerate(20);

        System.out.println(car1.speed); // 20
        System.out.println(car2.speed); // 60, unaffected by car1's change

        CarDemo car3 = new CarDemo();
        car3.make = "Toyota";

        CarDemo car4 = new CarDemo();
        car4.make = "Toyota";

        System.out.println(car3 == car4); // false, two different objects
        System.out.println(car4 == car4); // true, the same object
    }
}

// लक्षात ठेवा:
// - एक Class → अनेक Objects तयार करू शकतो.
// - प्रत्येक Object → स्वतःची स्वतंत्र Instance Fields ची Copy ठेवतो.
// - एका Object मधील बदल → दुसऱ्या Object च्या State वर परिणाम करत नाही.
