
// लक्षात ठेवा: Array चा clone() हा नवीन Array तयार करतो, पण तो shallow copy असतो. Array मध्ये objects चे references असतील, तर त्या objects ची स्वतंत्र Copy तयार होत नाही.

public class CloneMethod {
    public static void main(String[] args) {
        int[] original = { 1, 2, 3 };

        int[] copy = original.clone();

        copy[0] = 69;
        System.out.println(original[0]); // 1, unaffected, this really is a separate array
        System.out.println(copy[0]); // 69
    }
}
