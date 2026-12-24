import java.util.*;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> line = new LinkedList<>();

        line.offer("Ann");
        line.offer("Ben");
        line.offer("Cid");

        // System.out.println(line); // [Ann, Ben, Cid]
        System.out.println(line.poll()); // Ann (return and remove)
        System.out.println(line); // [Ben, Cid]

    }
}