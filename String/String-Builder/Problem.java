
public class Problem {
    public static void main(String[] args) {
        String result = "";

        for (int i = 1; i <= 5; i++) {
            result += i; // each time new string create kar raha hai
            // because String is immutable
            // so we will use StringBuilder
        }

        System.out.println(result); // 12345
    }
}
