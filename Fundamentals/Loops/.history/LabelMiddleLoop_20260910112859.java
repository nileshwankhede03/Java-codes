public class LabelMiddleLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            middle:
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    if (k == 1) {
                        continue middle; // skips to the next j, outer i is unaffected
                    }
                    System.out.println(i + "," + j + "," + k);
                }
            }
        }
    }
}
