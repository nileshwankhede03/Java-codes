
public class Template {
    public static void main(String[] args) {
        String template = """
                Name : %s
                Role : %s
                Years : %d
                """;

        String filled = template.formatted("Nilesh", "Software developer", 4);
        System.out.println(filled);
    }
}
