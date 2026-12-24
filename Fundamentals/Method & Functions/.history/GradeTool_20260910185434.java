public class GradeTool {

    // This does NOT compile: if grade is below 75, no branch returns anything
    public static String gradeLetterBroken(int grade) {
        if (grade >= 90) {
            return "A";
        } else if (grade >= 75) {
            return "B";
        }
        // missing return here: compile error "missing return statement"
    }

    // This compiles: every possible path ends in a return
    public static String gradeLetterFixed(int grade) {
        if (grade >= 90) {
            return "A";
        } else if (grade >= 75) {
            return "B";
        } else {
            return "C";
        }
    }

    
}