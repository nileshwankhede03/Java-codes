// Easy Visual 🧠
// Input:

// Alice␣␣␣␣25␣␣3.6
//         ↓
// StringTokenizer
//         ↓
// Alice | 25 | 3.6
// Main Rule 🔥

// StringTokenizer मध्ये continuous whitespace automatically एक separator म्हणून treat होते.

// म्हणून user ने accidentally 2, 3 किंवा 10 spaces दिल्या तरी tokens मध्ये empty value तयार होत नाही.

import java.util.StringTokenizer;

public class StringTokenizerReadsWholeString {
    public static void main(String[] args) {
        String line = "Rahim 90 Nanded";
        StringTokenizer tokenizer = new StringTokenizer(line);
        String name = tokenizer.nextToken();
        int marks = Integer.parseInt(tokenizer.nextToken());
        String city = tokenizer.nextToken();

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
    }
}
