import java.util.TreeSet;

class Player implements Comparable<Player> {
    String name;
    int score;

    Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(Player other) {
        return Integer.compare(this.score, other.score);
    }
}

public class Leaderboard {
    public static void main(String[] args) {
        TreeSet<Player> board = new TreeSet<>();

        board.add(new Player("", 0))
    }
}
