
/*
replace(target, replacement) returns a new String with every literal occurrence of target swapped for replacement. It matters that this is a literal replacement, not a regular expression, unlike replaceAll(), which does treat its first argument as a regex pattern. A period or a plus sign passed to replace() is matched as an ordinary character, not a wildcard.


*/
public class Topic6 {
    public static void main(String[] args) {

        String path = "2024.01.15";
        System.out.println(path.replace(".", "-")); // 2024-01-15, the period is matched literally

        String greeting = "hi hi hi";
        System.out.println(greeting.replace("hi", "hello")); // hello hello hello

        // Character overload
        System.out.println("mississippi".replace('s', 'z')); // mizzizzippi

        String version = "17.0.21";

        System.out.println(version.replace(".", "-")); // 17-0-21
        System.out.println(version.replaceAll(".", "-")); // -------
    }
}