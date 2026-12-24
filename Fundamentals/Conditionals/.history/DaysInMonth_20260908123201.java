public class DaysInMonth {
    static int daysInMonth(int month, boolean isLeapYear) {
        int days;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                days = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;
            case 2:
                days = isLeapYear ? 29 : 28;
                break;
            default:
                days = 0;
        }
        return days;
    }

    public static void main(String[] args) {
        System.out.println(daysInMonth(2, true)); // 29
        System.out.println(daysInMonth(4, false)); // 30
    }
}