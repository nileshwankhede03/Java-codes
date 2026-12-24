public class InfiniteForLoop {
    public static void main(String[] args) {
        for (;;) {
            System.out.println("running...");

            return;
        }

        //  unreachable code cannot be placed here
    }
}
