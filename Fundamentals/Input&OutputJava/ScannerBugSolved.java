import java.util.*;
// next() → first space tak; nextLine() → next Enter tak, spaces included.
public class ScannerBugSolved {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age : ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter name : ");
        String name = sc.nextLine();

        System.out.println(name);
        System.out.println(age);

        sc.close();

    }
}