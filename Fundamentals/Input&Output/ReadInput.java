import java.util.Scanner;

public class ReadInput {
    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);

        System.err.println("Enter your name : ");
        String name = sobj.nextLine();

        System.err.println("Enter your age : ");
        int age = sobj.nextInt();

        System.out.println("Your data is : ");
        System.out.println("Name is : " + name + " & Age is : " + age);
    }
}
