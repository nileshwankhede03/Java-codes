// (int... nums) it would treat a parameter declared int[] nums.
public class VarargsDemo {
    public static void printAllX(String... words) {
        System.out.println("Count: " + words.length);
        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }
    }

    public static void printAll(String... words) {
        for (String word : words) {
            System.out.println(word);
        }
    }

    public static void main(String[] args) {
        printAll("one");
        printAll("one", "two", "three");
        printAll(); // zero arguments is perfectly legal
    }
}
