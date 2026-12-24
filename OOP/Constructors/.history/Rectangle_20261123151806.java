public class Rectangle {
    int width;
    int height;

    Rectangle() {
        this(1, 1);
    }

    Rectangle(int side) {
        this(side, side);
    }

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
        System.out.println("Rectangle created: " + width + " x " + height);
    }
}
