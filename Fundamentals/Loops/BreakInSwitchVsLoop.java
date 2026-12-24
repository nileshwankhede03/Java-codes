public class BreakInSwitchVsLoop {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            switch (i) {
                case 2:
                    System.out.println("Skipping detailed handling for 2");
                    break; // exits only the switch, the for loop continues

                default:
                    System.out.println("Handling value " + i);
            }
            System.out.println("End of loop body for i = " + i);
        }
    }
}
