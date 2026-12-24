import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Leaderboard {
    private final List<Integer> scores = new ArrayList<>();

    void submit(int score) {
        scores.add(score);
    }

    List<Integer> snapshot() {
        List<Integer> sorted = new ArrayList<>(scores);
        Collections.sort(sorted);
        Collections.reverse(sorted); // highest score first
        return Collections.unmodifiableList(sorted);
    }

    int topScore() {
        return Collections.max(scores);
    }

    int tiesForTop() {
        return Collections.frequency(scores, topScore());
    }
}

public class Demo {
    public static void main(String[] args) {
        Leaderboard board = new Leaderboard();
        board.submit(88);
        board.submit(95);
        board.submit(95);
        board.submit(60);

        System.out.println(board.snapshot()); // [95, 95, 88, 60]
        System.out.println(board.topScore()); // 95
        System.out.println(board.tiesForTop()); // 2
    }
}