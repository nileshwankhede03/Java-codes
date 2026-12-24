
import java.util.*;

/*
लक्षात ठेव: hashCode() Bucket शोधतो आणि equals() Duplicate तपासतो. Custom Classes मध्ये दोन्ही योग्य Override केले नाहीत, तर HashSet योग्य प्रकारे Duplicate Elements ओळखू शकणार नाही.
*/
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Compare field values
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student other = (Student) obj;

        return this.id == other.id
                && Objects.equals(this.name, other.name);
    }

    // Generate hash based on field values
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class Main {
    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        Student s1 = new Student(101, "Sam");
        Student s2 = new Student(101, "Sam");

        students.add(s1);
        students.add(s2);

        System.out.println(students.size()); // 1
    }
}
