public class LinearSearchWithBreak {
    public static void main(String[] args) {
        int[] values = { 4, 7, 2, 9, 1 };
        int target = 2;
        int foundIndex = -1;

        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                foundIndex = i;
                break; // no need to keep scanning once found
            }
        }
        System.out.println("Found at index: " + foundIndex);

    }
}
