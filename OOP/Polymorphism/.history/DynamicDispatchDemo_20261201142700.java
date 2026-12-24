class Shape {
    double area() {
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
        return Math.PI * radius * radius;
    }
}

class Square extends Shape {
    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}

public class DynamicDispatchDemo {
    public static void main(String[] args) {
        Shape shape1 = new Square(3);
        Shape shape2 = new Circle(4);

        System.out.println(shape1.area()); // 9.0 // runs Circle's area()
        System.out.println(shape2.area()); // 50.26548245743669 // runs Circle's area()
    }
}
