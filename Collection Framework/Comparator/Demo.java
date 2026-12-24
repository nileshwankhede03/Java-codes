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

class ByNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return a.getName().compareTo(b.getName());
    }
}

public class Demo {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(
                List.of(new Student("Riya", 8.7),
                        new Student("Aman", 9.4),
                        new Student("Kabir", 7.9)));

        Collections.sort(students, new ByNameComparator());
        System.out.println(students);
        // [Aman ( 9.4 ) , Kabir ( 7.9 ) , Riya ( 8.7 ) ] alphabetical by name

        Comparator<Student> byGpa = (a, b) -> Double.compare(a.getGpa(), b.getGpa());
        Collections.sort(students, byGpa);
        System.out.println(students);
        // [Kabir (7.9), Riya (8.7), Aman (9.4)], ascending by GPA

    }
}
