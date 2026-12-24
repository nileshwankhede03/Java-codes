import java.util.*;
import java.util.Comparator;

class Student {
    private final String name;
    private final double gpa;

    Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return name + " ( " + gpa + " ) ";
    }
}

public class thenComparingTieVishay {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Riya", 8.7),
                new Student("Aman", 8.7),
                new Student("Kabir", 9.4)));

        Comparator<Student> byGpaThenName = Comparator.comparingDouble(Student::getGpa)
                .thenComparing(Student::getName);
        students.sort(byGpaThenName); // same output: Collections.sort(students, byGpaThenName);

        System.out.println(students);
        // [Aman (8.7), Riya (8.7), Kabir (9.4)], tied GPA broken alphabetically by name
    }
}
