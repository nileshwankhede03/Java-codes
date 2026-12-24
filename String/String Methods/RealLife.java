import java.util.Arrays;

public class RealLife {
    public static void main(String[] args) {
        String rawLine = "   riya , 29 , bengaluru   ";

        String cleaned = rawLine.strip(); // "riya , 29 , bengaluru"

        String[] fields = cleaned.split(",");
        String name = fields[0].strip().toUpperCase();
        int age = Integer.parseInt(fields[1].strip());
        String city = fields[2].strip();

        System.out.println(name + " is " + age + " and lives in " + city);

    }
}
