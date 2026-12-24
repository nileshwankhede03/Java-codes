// The Bug: HashSet Without equals() and hashCode()

import java.util.*;

public class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // No equals() or hashCode() override, both are inherited from Object.

    public static void main(String[] args) {
        Set<Point> points = new HashSet<>();

        points.add(new Point(3, 4));
        points.add(new Point(3, 4)); // logically a duplicate

        System.out.println(points.size()); // 2, the bug: both were kept

    }
}
