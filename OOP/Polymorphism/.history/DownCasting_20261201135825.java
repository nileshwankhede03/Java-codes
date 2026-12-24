
// Downcasting (Superclass → Subclass)
// Superclass reference पुन्हा Subclass reference मध्ये convert करणे म्हणजे Downcasting.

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

public class DownCasting {
    public static void main(String[] args) {
        Shape shape = new Circle(); // Upcasting

        // Downcasting
        Circle circle = (Circle) shape;

        circle.display();
        circle.area();

        // This is Shape
        // Area of Circle

    }
}

/*

*/