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

public class ReversedMethod {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Riya", 8.7),
                new Student("Aman", 9.4),
                new Student("Kabir", 7.9)));

        Comparator<Student> byGpaDescending = Comparator.comparingDouble(Student::getGpa).reversed();
        Collections.sort(students, byGpaDescending);

        System.out.println(students);

        // [Aman (9.4), Riya (8.7), Kabir (7.9)], highest GPA first

    }
}
