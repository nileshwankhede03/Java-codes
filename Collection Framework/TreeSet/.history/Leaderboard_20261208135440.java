import java.util.TreeSet;
/*
// Ascending
Integer.compare(a, b);

// Descending
Integer.compare(b, a);
*/
class Player implements Comparable<Player> {
    String name;
    int score;

    Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(Player other) {
        return Integer.compare(other.score, this.score);
    }

    @Override
    public String toString() {
        return "Player [name=" + name + ", score=" + score + "]";
    }

}

public class Leaderboard {
    public static void main(String[] args) {
        TreeSet<Player> board = new TreeSet<>();

        board.add(new Player("Ana", 1450));
        board.add(new Player("Ben", 1600));
        board.add(new Player("Cid", 1200));

        // System.out.println(board);

        board.add(new Player("Dax", 1800)); // board stays sorted immediately

        // System.out.println(board);

        System.out.println("Top player: " + board.first().name); // Dax

        for (Player player : board) {
            System.out.println(player.name + " : " + player.score);
        }

    }
}
