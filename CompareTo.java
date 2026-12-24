
public class CompareTo {
    public static void main(String[] args) {
        int result = "Apple".compareTo("Banana");

        if (result < 0) {
            System.out.println("Apple comes first");
        } else if (result == 0) {
            System.out.println("Both are equal");
        } else {
            System.out.println("Apple comes after Banana");
        }
    }
}