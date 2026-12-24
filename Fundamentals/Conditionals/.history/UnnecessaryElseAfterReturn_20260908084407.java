// Guard Clause Style

public class UnnecessaryElseAfterReturn {
    // works, but the else is not actually necessary here
    static String describeVerbose(int score) {
        if (score >= 40) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    // once the if branch returns, no else is needed at all
    static String describeGuardClause(int score) {
        if (score >= 40) {
            return "Pass";
        }
        return "Fail";
    }

    public static void main(String[] args) {
        System.out.println(describeVerbose(85));
        System.out.println(describeGuardClause(30));
    }
}