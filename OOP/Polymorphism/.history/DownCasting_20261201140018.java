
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
 * 4. Difference at a glance
 * Upcasting                                                         Downcasting
 * Subclass → Superclass                                          Superclass → Subclass
 * Implicit (Automatic)                                           Explicit (Manual)
 * Casting लिहावे लागत नाही                                           Casting आवश्यक आहे
 * Safe                                                         चुकीचा cast केल्यास ClassCastException
 * Subclass-specific methods reference द्वारे access करता येत नाहीत    * Subclass-specific methods access करता येतात
 * 
 * One-line trick to remember:
 * - Upcasting: Shape s = new Circle();
 * - Downcasting: Circle c = (Circle) s;
 * Practical tip: Downcasting करण्यापूर्वी instanceof वापरून actual object चा
 * type तपासू शकतो.
 * 
 * if (shape instanceof Circle) {
    *Circle c = (Circle) shape;
    *c.area();
*}
 */
