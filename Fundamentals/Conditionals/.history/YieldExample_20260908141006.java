public class YieldExample {
    public static void main(String[] args) {
        int score = 85;
        const result = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            
            default -> {
                if (score < 0) {
                    yield "Invalid score";
                }
                yield "F";
            }
        };
    }
}
