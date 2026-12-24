
record Student(int id, String name) {
}
/*
 * Java Automatically Generate करते:
 * - Constructor
 * - equals()
 * - hashCode()
 * - toString()
 */

public class RecordDemo {
    public static void main(String[] args) {
         Student s1 = new Student(101, "Sam");
        Student s2 = new Student(101, "Sam");

        System.out.println(s1.equals(s2)); // true

        System.out.println(s1.hashCode() == s2.hashCode()); // true

        System.out.println(s1);
        // Student[id=101, name=Sam]
    }
    }
}