import java.util.Scanner;

public class ScannerBug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.err.print("Enter your age : ");
        int age = sc.nextInt(); // 22\n cursor \n var rahnar and nextLine() current cursor to Enter paryant read karen and tyat kahi nahi so empty string read honar so ti line Consume karayla sc.nextLine() use kru extra and trap jayega. 

        System.out.print("Enter your name : ");
        String name = sc.nextLine();

        System.out.println(name);
        System.out.println(age);

        sc.close();
    }
}