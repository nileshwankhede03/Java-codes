
public class JoinMethod {
    public static void main(String[] args) {
        String csv = String.join(",", "Apple", "Banana", "cherry");
        System.out.println(csv);

        java.util.List<String> tags = java.util.List.of("java", "strings", "tutorials");
        String tagLine = String.join(" ", tags);
        System.out.println(tagLine);

        String path = String.join("/", "user", "local", "bin");
        System.out.println(path);
    }
}
