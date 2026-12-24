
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
        // असे का झाले?
        // 1. replace(".", "-") मध्ये . म्हणजे प्रत्यक्ष Full Stop. त्यामुळे फक्त Full
        // Stops - ने Replace झाले.
        // 2. replaceAll(".", "-") मध्ये . हा Regex मधील Wildcard आहे. तो Newline वगळता
        // कोणत्याही एका Character शी Match होतो. त्यामुळे 1, 7, ., 0, ., 2, 1 हे सर्व
        // Characters - ने Replace झाले.

        // replaceAll() वापरून फक्त Full Stop Replace कसा करायचा?
        // Regex मध्ये Full Stop चा Literal अर्थ घेण्यासाठी त्याच्या आधी Backslash (\)
        // वापरता येतो. Java String मध्ये Backslash Escape करावा लागतो, म्हणून दोन
        // Backslashes लिहितो.
        System.out.println(version.replaceAll("\\.", "-"));
    }
}