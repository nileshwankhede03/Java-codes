import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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

public class comparingMethod {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(new Student("Riya", 8.7),
                new Student("Aman", 9.4),
                new Student("Kabir", 7.9)));

        Comparator<Student> byGpa = Comparator.comparing(Student::getGpa);
        Collections.sort(students, byGpa);
        System.out.println(students);

        // comparingDouble avoids boxing each gpa into a Double object
        Comparator<Student> byGpaEfficient = Comparator.comparingDouble(Student::getGpa);
        Collections.sort(students, byGpaEfficient);
        System.out.println(students);

        // Prefer comparingDouble,comparingInt,comparingLong for primitives

    }
}
