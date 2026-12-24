public class ArrowSyntaxExample {
    public static void main(String[] args) {
        int day = 6;
        String type;

        switch (day) {
            case 1, 2, 3, 4, 5 -> type = "Weekday";
            case 6, 7 -> type = "WeekEnd";
            default -> type = "Invalid";
        }

        System.out.println(type);

        int day2 = 3;

        String result = switch (day2) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "WednesDay";
            default -> "Unknown";
        };

        System.out.println(result);
    }
}
