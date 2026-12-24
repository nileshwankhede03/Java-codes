
interface Drivable {
    void accelerate();
}

interface Insurable {
    double calculatePremium();
}

public class Car implements Drivable, Insurable {
    @Override
    public void accelerate() {
        System.out.println("Car accelerating");
    }

    @Override
    public double calculatePremium() {
        return 500.0;
    }
}
