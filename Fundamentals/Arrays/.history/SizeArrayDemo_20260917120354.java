
public class SizeArrayDemo {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        System.out.println(numbers[0]); // 0, the default value for int

        boolean[] flags = new boolean[3];
        System.out.println(flags[0]); // false, the default for boolean

        String[] names = new String[3];
        System.out.println(names[0]); // null, the default for any object type

        char[] alphabets = new char[3];
        System.out.println(alphabets[0]); // the null character, unicode value 0
    }
}
