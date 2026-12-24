// delete(start, end) removes the characters from index start up to, but not including, index end, exactly like the end index rule in String's substring(). deleteCharAt(index) removes exactly one character at that index. Both edit the buffer in place and return the same StringBuilder.

public class Delete {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello, World");
        sb.delete(5, 7);
        System.out.println(sb); // HelloWorld, the comma and the space are both gone

        StringBuilder sb2 = new StringBuilder("Hello!!!");
        System.out.println(sb2.capacity());
        sb2.deleteCharAt(7).deleteCharAt(6).deleteCharAt(5);
        System.out.println(sb2); // Hello, all three exclamation marks removed one at a time

    }
}
