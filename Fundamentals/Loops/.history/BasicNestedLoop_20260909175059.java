public class BasicNestedLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("i = " + i + " , j = " + j);
            }
        }
    }
}

nileshbhausahebwankhede@Nileshs-MacBook-Air Loops % cd "/Users/nileshbhausahebwankhede/Desktop/AlgoeithmXlr8IO/Fundamentals/Loops/" && javac BasicNestedLoop.java && java BasicNestedLoop
// i = 0 , j = 0
// i = 0 , j = 1
// i = 0 , j = 2
// i = 1 , j = 0
// i = 1 , j = 1
// i = 1 , j = 2
// i = 2 , j = 0
// i = 2 , j = 1
// i = 2 , j = 2
