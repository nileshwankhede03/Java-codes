class Shape {
    double area() {
        System.out.println("shapew method called...");

        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        System.out.println("circle method called...");
        return Math.PI * radius * radius;
    }

}

public class MethodOverriding {
    public static void main(String[] args) {
        Shape shape = new Circle(12.2);

        System.out.println(shape.area());
    }
}