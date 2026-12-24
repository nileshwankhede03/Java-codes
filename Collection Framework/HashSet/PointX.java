import java.util.*;

// The Fix: Overriding equals() and hashCode() Correctly
/*
Most IDEs can generate a correct equals() and hashCode() pair from a class's fields automatically. In Java 16 and later, declaring a class as a record generates both methods, along with a constructor and toString(), with no manual code required at all.
*/
public class PointX {
    int x, y;

    PointX(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof PointX))
            return false;

        PointX other = (PointX) o;

        return this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public static void main(String[] args) {
        Set<PointX> points = new HashSet<>();

        points.add(new PointX(3, 4));
        points.add(new PointX(3, 4)); // now correctly recognized as a duplicate

        System.out.println(points.size()); // 1, fixed
    }
}
