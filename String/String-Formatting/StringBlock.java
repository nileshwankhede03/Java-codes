// Text Block कसे लिहायचे?
// Text Block लिहिताना काही नियम पाळावे लागतात:
// 1. Text Block सुरू करण्यासाठी तीन Double Quotes (""") वापरावे लागतात.
// 2. Opening Triple Quotes नंतर लगेच Line Break असणे आवश्यक आहे. म्हणजेच त्याच ओळीवर कोणताही Text लिहिता येत नाही.
// 3. त्यानंतर आवश्यक असलेला Text प्रत्येक ओळीमध्ये लिहिता येतो.
// 4. Text Block बंद करण्यासाठी पुन्हा तीन Double Quotes (""") वापरावे लागतात. हे Closing Quotes स्वतंत्र ओळीवर किंवा शेवटच्या Character नंतर त्याच ओळीवर लिहिता येतात.

public class StringBlock {
    public static void main(String[] args) {
        String traditional = "{\n" +
                "  \"name\": \"Maria\",\n" +
                "  \"role\": \"Engineer\"\n" +
                "}";

        String textBlock = """
                {
                  "name": "Maria",
                  "role": "Engineer"
                }""";

        System.out.println(traditional.equals(textBlock)); // true, both produce the exact same String

        String aligned = """
                Line One
                Line Two
                """;
        // closing quote lines up with the content, all shared indentation is stripped

        String lessIndented = """
                    Line One
                    Line Two
                """;
        // closing quote sits further left than the content, so less indentation counts
        // as common, and some of it survives in the result

        System.out.println(aligned.equals(lessIndented)); // false, the two contain different leading white space
    }
}
