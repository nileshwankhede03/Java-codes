import java.util.Scanner;

public class RealLife {
    public static void main(String[] args) {
        String storedUsername = "admin";
        String typedUsername = new Scanner(System.in).nextLine();

        // BUGGY: compares object identity, typedUsername is never pooled

        if (storedUsername == typedUsername) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied"); // this branch runs even though the text matches exactly
        }

    }
}
