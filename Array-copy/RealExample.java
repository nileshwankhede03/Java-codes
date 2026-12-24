
class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class RealExample {
    public static void main(String[] args) {
        Student[] roster = {
                new Student("Zoya", 78),
                new Student("Kabir", 85)
        };

        Student[] backup = roster.clone();

        for (Student s : roster) {
            s.score += 5; // applying a curve to every student
        }

        System.out.println(backup[0].score); // 83, the backup changed too, it was never independent

    }
}
