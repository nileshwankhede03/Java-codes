public class CodeExtensible {
    // Brittle alternative: checking types explicitly
    void printAreaBrittle(Object shape) {
        if (shape instanceof Circle) {
            Circle c = (Circle) shape;
            System.out.println(Math.PI * c.radius * c.radius);
        } else if (shape instanceof Square) {
            Square sq = (Square) shape;
            System.out.println(sq.side * sq.side);
        }

        // Adding a Triangle later means editing this method again.

    }

    // Polymorphic alternative: never needs to change
    void printArea(Shape shape) {
        System.out.println(shape.area());
        // Adding a Triangle later requires zero changes here.

    }
}
