public class Rectangle {
    int width;
    int height;

    Rectangle() {

    }

    Rectangle() {
        this(side,side);
    }

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
        System.out.println("Rectangle created: " + width + " x " + height);
    }
}
