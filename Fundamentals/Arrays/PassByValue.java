public class PassByValue {
    static void change(int[] arr) {
        arr[0] = 358;
    }

    public static void main(String[] a) {
        int[] numbers = { 10, 20, 30 };

        change(numbers);

        System.out.println(numbers[0]); // 358
        // because numbers & arr cha ref same aahe so OG array madhe change hoil
        // numbers आणि arr हे दोन्ही एकाच Array कडे Point करतात.
    }
}