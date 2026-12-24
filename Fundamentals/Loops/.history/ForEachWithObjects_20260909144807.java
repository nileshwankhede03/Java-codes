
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
        Student[] students = {
                new Student("Nilesh"),
                new Student("Rahul")
        };
    }
}
