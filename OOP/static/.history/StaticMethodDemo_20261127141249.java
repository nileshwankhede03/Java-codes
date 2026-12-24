
class TemperatureConverter {
    static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }
}

public class StaticMethodDemo {
    public static void main(String[] args) {
        double result = TemperatureConverter.celsiusToFahrenheit(100.0);
        System.out.println(result); // 212.0
    }
}
