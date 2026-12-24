import java.util.Arrays;

public class RealLife {
    public static void main(String[] args) {
        String rawLine = "   riya , 29 , bengaluru   ";

        String cleaned = rawLine.strip(); // "riya , 29 , bengaluru"

        String[] fields = cleaned.split(",");
        String name = fields[0].strip().toUpperCase();
        // System.out.println(name);
        int age = Integer.parseInt(fields[1].strip());
    }
}
