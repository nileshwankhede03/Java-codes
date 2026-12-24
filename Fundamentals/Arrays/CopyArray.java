import java.util.Arrays;

/*
marks.clone() मुळे नवीन Array तयार होतो. त्यामुळे बाहेरील marks[0] ची Value 50 केली तरी Student Class मधील मूळ साठवलेली Value 80 राहते.
 */
class Student {
    private int[] marks;

    Student(int[] marks) {
        this.marks = marks.clone();
    }

    public void displayMarks() {
        System.out.println("changes done in clone ref : " + marks[0]);
    }
}

public class CopyArray {
    public static void main(String[] args) {
        int[] marks = { 80, 90, 95 };

        Student s = new Student(marks);

        marks[0] = 50;

        System.out.println("OG Array : " + Arrays.toString(marks));

        s.displayMarks(); // 90
    }
}
