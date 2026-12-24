// 7. Splitting Into Parts: split()
/*
split(regex) breaks a String into pieces wherever the given regular expression matches, and returns the pieces as a String array. It is one of the most common ways to turn a single line of raw text, like a comma separated row, into individual fields ready for further processing.
*/
public class Topic7 {
    public static void main(String[] args) {
        String csvLine = "Riya,29,Bengaluru";

        String[] fields = csvLine.split(",");

        System.out.println(fields.length); // 3
        System.out.println(fields[0]); // Riya
        System.out.println(fields[2]); // Bengaluru

        // A regex special character must be escaped, a period needs \\.
        String parts = "2024.01.15";

        String[] partsArr = parts.split("\\.");
        System.out.println(partsArr[1]); // 01
    }
}