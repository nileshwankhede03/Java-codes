public class WrongOrderBug {
    // BUG: checks the loosest condition first
    static char gradeWrong(int score) {
        if(score >= 60)
        return 'F';
    }
    public static void main(String[] args) {
        
    }
}
