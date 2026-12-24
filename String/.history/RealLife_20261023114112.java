public class RealLife {
    public static void main(String[] args) {
        String rawLine = "   riya , 29 , bengaluru   ";

        String cleaned = rawLine.strip(); // "riya , 29 , bengaluru"
        System.out.println(cleaned);

        String[] fields = cleaned.split(",");
    }
}
