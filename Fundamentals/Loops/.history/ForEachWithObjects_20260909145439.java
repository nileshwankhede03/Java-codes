
class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    void changeName(String name) {
        this.name = name;
        System.out.println();
    }
}

public class ForEachWithObjects {
    public static void main(String[] args) {
        Student[] stud = {
                new Student("Nilesh"),
                new Student("Rahul"),
        };

        for (Student student : stud) {
            student.changeName("Updated");
        }

        // Updated values print करणे
        for (Student student : students) {
            System.out.println(student.name);
        }
    }
}
