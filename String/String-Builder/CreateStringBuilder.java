
public class CreateStringBuilder {
    public static void main(String[] args) {
        StringBuilder empty = new StringBuilder(); // "", capacity 16 character (by default)
        StringBuilder greeting = new StringBuilder("hi"); // "Hi", capacity 2 + 16 = 18
        StringBuilder reserved = new StringBuilder(100); // "", capacity 100 (int parameter capacity sangto for reserve)

        System.out.println(empty.length()); // 0
        System.out.println(greeting.length()); // 2

        System.out.println("empty => charachters capacity of StringBuilder : " + empty.capacity()); // 16
        System.out.println("greeting => charachters capacity of StringBuilder : " + greeting.capacity()); // 16+2 = 18
        System.out.println("reserved => charachters capacity of StringBuilder : " + reserved.capacity()); // 100

    }
}
