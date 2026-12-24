class Rectangle {
    int width;
    int height;

    Rectangle() {
        width = 1;
        height = 1;
    }

    Rectangle(int side) {
        width = side;
        height = side;
    }

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        Rectangle unit = new Rectangle();
        Rectangle square = new Rectangle(5);
        Rectangle rect = new Rectangle(4, 6);

        System.out.println(unit.width + " x " + unit.height);
        System.out.println(square.width + " x " + square.height);
        System.out.println(rect.width + " x " + rect.height);
    }
}