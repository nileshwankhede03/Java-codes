
class Rectangle {
    int height;
    int width;

    Rectangle(){
        this(width, height)
    }
    Rectangle(int side) {
        this(side, side);
    }

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle unit = new Rectangle();
        Rectangle square = new Rectangle(5);
        Rectangle rect = new Rectangle(4, 6);

        System.out.println("unit area: " + unit.area());
        System.out.println("square area: " + square.area());
        System.out.println("rect area: " + rect.area());
    }
}
