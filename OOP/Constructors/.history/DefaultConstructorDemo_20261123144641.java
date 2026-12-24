class Point {
    int x;
    int y;
    // No constructor is written here, so Java supplies a default,
    // no-argument constructor automatically.
}

public class DefaultConstructorDemo {
    public static void main(String[] args) {
        Point p = new Point();
        System.out.println(p.x); // 0, the default value for int
        System.out.println(p.y); // 0
    }
}
