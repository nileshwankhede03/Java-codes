public class ContinueWhileFixed {
    public static void main(String[] args) {
        int i = -1;

        while (i < 4) {
            i++; // runs first, every single time, continue cannot skip it

            if (i == 2) {
                continue;
            }
            System.out.println(i);
        }
    }
}
