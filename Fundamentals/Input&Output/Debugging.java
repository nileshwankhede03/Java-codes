
public class Debugging {
    public static void main(String[] args) {
        double pi = 3.1415456534;

        System.out.println("DEBUG: pi is " + pi);

        System.out.println("DEBUG: cal1 is " + (pi * 100));
        System.out.println("DEBUG: Math.random() is " + Math.round(pi * 100));
        System.out.println("DEBUG: Final ans is, " + Math.round(pi * 100) / 100.00);
    }
}
