import java.io.*;

public class ObligationChainDemo {

    static void level3() throws IOException {
        throw new IOException("Disk read failed");
    }

    static void level2() throws IOException {
        level3(); // declares throws IOException, passes the obligation up
    }

    static void level1() {
        try {
            level2();
        } catch (IOException e) {
            System.out.println("Handled at level 1: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        level1();
    }
}
// Handled at level 1: Disk read failed