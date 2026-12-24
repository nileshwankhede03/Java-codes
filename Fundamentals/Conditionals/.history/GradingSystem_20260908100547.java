// Golden Rule 🏆
// The final else runs only when none of the if or else if conditions above it are true. It is optional, but without it, if no condition matches, the entire ladder simply does nothing and execution continues afterward.

public class GradingSystem {
    static char gradeCorrect(int score) {
        if (score >= 90) {
            return 'A';
        } else if (score >= 80) {
            return 'B';
        } else if (score >= 70) {
            return 'C';
        } else if (score >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public static void main(String[] args) {
        System.out.println(gradeCorrect(95)); // A
        System.out.println(gradeCorrect(62)); // D
        System.out.println(gradeCorrect(40)); // F

        int marks = 85;
        boolean attendance = true;

        if (marks >= 40) {

            if (attendance) {
                System.out.println("Student Passed");
            }
        }
    }
}
// Easy Memory Rule 🧠

// if → First case
// else if → Another specific case
// else if → Another specific case
// else → EVERYTHING ELSE