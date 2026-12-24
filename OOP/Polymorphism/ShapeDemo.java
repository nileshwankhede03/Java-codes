
class Shape {
    double area() {
        return 0;
    }

    String describe() {
        return "A shape with area " + area();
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

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(3), new Square(4), new Circle(1) };

        for (Shape shape : shapes) {
            System.out.println(shape.describe());
        }
    }
}

/*
 * A shape with area 28.274333882308138
 * A shape with area 16.0
 * A shape with area 3.141592653589793
 */
