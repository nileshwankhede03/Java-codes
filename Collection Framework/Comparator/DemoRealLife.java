import java.util.ArrayList;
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

public class DemoRealLife {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Riya", 8.7),
                new Student("Aman", 9.4),
                new Student("Kabir", 8.7)));

        List<Student> byNameAsc = new ArrayList<>(students);
        byNameAsc.sort(Comparator.comparing(Student::getName));
        System.out.println(byNameAsc);
        // [Aman (9.4), Kabir (8.7), Riya (8.7)]

        List<Student> byGpaDesc = new ArrayList<>(students);
        byGpaDesc.sort(Comparator.comparingDouble(Student::getGpa).reversed());
        System.out.println(byGpaDesc);
        // [Aman ( 9.4 ) , Riya ( 8.7 ) , Kabir ( 8.7 ) ]

        List<Student> byGpaThenName = new ArrayList<>(students);
        byGpaThenName.sort(Comparator.comparingDouble(Student::getGpa).thenComparing(Student::getName));
        System.out.println(byGpaThenName);
        // [Kabir ( 8.7 ) , Riya ( 8.7 ) , Aman ( 9.4 ) ]
    }
}
