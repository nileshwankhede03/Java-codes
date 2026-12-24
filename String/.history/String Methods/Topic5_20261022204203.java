/*
Removing Whitespace: trim() and strip()

trim() removes any leading and trailing characters whose code point is less than or equal to U+0020, which covers the ordinary ASCII space along with a handful of control characters, but nothing beyond that.

strip(), added in Java 11, is the more correct, Unicode aware replacement, it removes anything Character.isWhitespace() considers whitespace, which includes a broader range of Unicode space characters that trim() simply does not recognize. stripLeading() and stripTrailing() do the same thing but from only one side.

Method	काय करते?
trim()	सुरुवातीचे आणि शेवटचे U+0020 किंवा त्यापेक्षा कमी code point असलेले characters काढते.
strip()	सुरुवातीचे आणि शेवटचे Character.isWhitespace() नुसार whitespace काढते.
stripLeading()	फक्त सुरुवातीचे whitespace काढते.
stripTrailing()	फक्त शेवटचे whitespace काढते.

*/

// prefer strip() in new code
// strip(), stripLeading(), and stripTrailing() were added specifically to fix trim()'s narrow, ASCII only definition of whitespace. Unless a codebase specifically needs to run on a version older than Java 11, strip() is the more correct default choice.

public class Topic5 {
    public static void main(String[] args) {
        String padded = "   hello   ";
        System.out.println("[" + padded.trim() + "]"); // [hello]
        System.out.println("[" + padded.strip() + "]"); // [hello]

        String leading = "   hello";
        System.out.println("[" + leading.stripLeading() + "]"); // [hello]
    }
}