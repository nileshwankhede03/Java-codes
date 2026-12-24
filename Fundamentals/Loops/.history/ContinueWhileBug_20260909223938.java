public class ContinueWhileBug {
    public static void main(String[] args) {
        int i = 0;
        // BUG: continue skips the i++ below, i never changes past 2
        while (i <= 5) {
            if (i == 2) {
                continue;
            }

            System.out.println(i);
            i++;
        }
    }
}
