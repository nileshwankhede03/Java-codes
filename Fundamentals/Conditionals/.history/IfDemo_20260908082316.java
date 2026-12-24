
public class IfDemo {
    public static void main(String[] args) {
        // Beginner Bug 😵
        int age = 15;

        if (age >= 18)
            System.out.println("You can vote.");
            System.out.println("Welcome to the voting system.");

        // Java actually असे पाहते: म्हणून second statement नेहमी execute होईल.
        // if (age >= 18)
        //     System.out.println("You can vote.");

        // System.out.println("Welcome to the voting system.");

                boolean isWeekend = false;

        if (isWeekend)
            System.out.println("Sleep in");
            System.out.println("Go for a walk"); // NOT part of the if, runs always

        System.out.println("Done");
    }
}