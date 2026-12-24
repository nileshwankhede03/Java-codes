public class YieldExample {
    public static void main(String[] args) {
        int score = 85;
        String result = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            default -> {
                if (score < 0) {
                    yield "Invalid score";
                }
                yield "F";
            }
        };

        System.out.println(result);
        System.out.println("Method is still running");
    }
}
