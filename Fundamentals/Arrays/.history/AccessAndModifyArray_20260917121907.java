// Once an array holds values, you read or overwrite a single element by placing its index inside square brackets after the array's name. Indexing works identically whether you are reading a value out or assigning a new one in.

public class AccessAndModifyArray {
    public static void main(String[] args) {
        int[] scores = { 85, 92, 78, 90, 88 };

        int firstScore = scores[0]; // reads 85
        scores[2] = 100; // overwrites the third element

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Index " + i + " : " + scores[i]);
        }

        int[] numbers = { 10, 20, 30, 40 };
        System.out.println(numbers.length); // 4, a field, no parentheses

        String text = "hello";
        System.out.println(text.length()); // 5, a method, parentheses required
    }
}
