import java.util.*;
// The Fix: Overriding equals() and hashCode() Correctly
/*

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
