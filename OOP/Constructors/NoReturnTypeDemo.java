class Rectangle {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    // This is a plain method, not a constructor, purely because it
    // declares a return type. It happens to share the class's name,
    // but new Rectangle(...) will never invoke it automatically.
    void Rectangle(int width, int height) {
        System.out.println("This never runs automatically from new");
    }
}

public class NoReturnTypeDemo {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(4, 5); // calls the constructor
        r.Rectangle(9, 9); // calls the plain method explicitly
    }
}
