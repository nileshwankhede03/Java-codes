
class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class RealExampleX {
    public static void main(String[] args) {
        Student[] roster = {
                new Student("Zoya", 78),
                new Student("Kabir", 85)
        };

        Student[] realBackup = new Student[roster.length];

        for (int i = 0; i < roster.length; i++) {
            realBackup[i] = new Student(roster[i].name, roster[i].score);
        }

        for (Student s : roster) {
            s.score += 5;
        }

        System.out.println(realBackup[0].score); // unchanged, this backup is truly independent
    }
}
