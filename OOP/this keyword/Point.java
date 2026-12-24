
// Instance method : jya method la object ne call karta yete (non-static method)

public class Point {
    int x;
    int y;

    Point() {
        this(0, 0); // this(...): दुसऱ्या constructor ला call
    }

    Point(int x, int y) {
        this.x = x; // this.x: Object मधील field
        this.y = y;
    }

    public static void main(String[] args) {

    }
}
