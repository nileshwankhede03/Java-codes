
// .equalsIgnoreCase(): Content Comparison Without Case Sensitivity

public class Topic3 {
    public static void main(String[] args) {
        String input = "YES";

        System.out.println(input.equals("yes")); // false, case sensitive
        System.out.println(input.equalsIgnoreCase("yes"));// true, case is ignored
    }
}