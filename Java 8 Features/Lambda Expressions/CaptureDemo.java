import java.util.ArrayList;
import java.util.List;

public class CaptureDemo {
    public static void main(String[] args) {
        List<Runnable> reminders = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            int hour = i * 4; // a fresh variable each turn, never reassigned
            reminders.add(() -> System.out.println("chase after " + hour + " hours"));
        }

        // the loop finished long ago; each lambda still has its own copy
        for (Runnable r : reminders) {
            r.run();
        }
    }
}
