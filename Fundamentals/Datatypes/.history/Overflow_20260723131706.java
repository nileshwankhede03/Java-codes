

public class Overflow {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE; // 2147483647
        System.out.println(max);

        max++;
        System.out.println(max); // -2147483648
    }
}
