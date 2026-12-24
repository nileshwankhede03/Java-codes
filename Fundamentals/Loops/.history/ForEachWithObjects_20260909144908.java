
class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    void changeName(String name) {
        this.name = name;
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

        System.out.println();
    }
}
