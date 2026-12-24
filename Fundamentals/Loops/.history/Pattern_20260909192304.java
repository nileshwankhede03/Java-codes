public class Pattern {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}

// 
// 1 = 5 - 4 = 1
// 1 2 = 5 - 3 = 2
// 1 2 3 = 5 - 2 = 3
// 1 2 3 4 = 5 - 1 = 4
// 1 2 3 4 5 = 5 - 0 = 5

