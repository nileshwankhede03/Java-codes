abstract class Shape {
    String name;

    Shape(String name) {
        System.out.println("Inside shape constructor");
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(String name, double radius) {
        super(name); // runs Shape's constructor, even though Shape itself can't be instantiated
        System.out.println("Inside circle constructor");

        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class ShapeXX {
    public static void main(String[] args) {
        // Shape shape = new Shape("generic"); // compile error, Shape is abstract
        Circle circle = new Circle("my circle", 5); // allowed, Circle is fully concrete
    }
}