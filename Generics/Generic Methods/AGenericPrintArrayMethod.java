public class AGenericPrintArrayMethod {
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        printArray(new String[] { "draft", "review", "publish" }); // draft review publish
        printArray(new Integer[] { 1, 2, 3 }); // 1 2 3
    }
}
