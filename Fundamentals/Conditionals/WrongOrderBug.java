public class WrongOrderBug {
    // BUG: checks the loosest condition first
    static char gradeWrong(int score) {
        if (score >= 60)
            return 'D';
        else if (score >= 70)
            return 'C';
        else if (score >= 80)
            return 'B';
        else if (score >= 90)
            return 'A';
        return 'F';
    }

    public static void main(String[] args) {
        System.out.println(gradeWrong(95)); // prints D, should be A
    }
}
