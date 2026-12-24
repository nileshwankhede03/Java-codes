
/*
आपण आतापर्यंत पाहिले की Integer आणि String सारख्या Built-in Classes मध्ये Comparable आधीपासून implement केलेले असते.
पण जेव्हा आपण स्वतःचा Custom Class तयार करतो, तेव्हा त्याचा Natural Ordering आपल्याला स्वतः define करावा लागतो.
यासाठी आपल्या Custom Class मध्ये Comparable<T> interface implement करावे लागते.

हे implement करण्यासाठी :
1. Class declare करताना implements Comparable<OwnClassName> लिहावे.
2. compareTo() method override करावी.
3. कोणत्या field च्या आधारावर objects sort करायचे आहेत, ते comparison logic compareTo() मध्ये लिहावे.
चला, हे एका practical example द्वारे समजून घेऊया.

3. कोणत्या Data Type साठी कोणती Method?
Data Type	                            Comparison Method
int	                                Integer.compare(a, b)
double	                            Double.compare(a, b)
long	                            Long.compare(a, b)
float	                            Float.compare(a, b)
String	                            a.compareTo(b)

for decending
Integer.compare(b, a);

*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

public class Custom {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Riya", 8.7),
                new Student("Aman", 9.4),
                new Student("Kabir", 7.9)));

        Collections.sort(students);
        System.out.println(students);
        // [Kabir (7.9), Riya (8.7), Aman (9.4)], ascending by GPA
    }
}
