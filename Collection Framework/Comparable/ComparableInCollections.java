
import java.util.*;

class Student implements Comparable<Student> {
    private final String name;
    private final double gpa;

    Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }

    @Override
    public String toString() {
        return name + " (" + gpa + ")";
    }

}

public class ComparableInCollections {
    public static void main(String[] args) {
        TreeSet<Student> ranked = new TreeSet<>();

        ranked.add(new Student("Riya", 8.7));
        ranked.add(new Student("Aman", 9.4));
        ranked.add(new Student("Kabir", 7.9));

        System.out.println(ranked.first()); // Kabir (7.9), lowest GPA first
        System.out.println(ranked.last()); // Aman (9.4), highest GPA last
    }
}
