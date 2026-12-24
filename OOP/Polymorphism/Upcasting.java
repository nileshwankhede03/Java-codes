
// Upcasting (Subclass → Superclass)
// Upcasting (Circle → Shape)
// Subclass चा object, Superclass reference मध्ये store करणे , म्हणजे Upcasting.

class Shape {
    void display() {
        System.out.println("This is Shape");
    }
}

class Circle extends Shape {
    void area() {
        System.out.println("Area of Circle");
    }
}

public class Upcasting {
    public static void main(String[] args) {
        Shape shape = new Circle();

        shape.display(); // This is Shape
        // shape.area(); // Not allowed
    }
}
