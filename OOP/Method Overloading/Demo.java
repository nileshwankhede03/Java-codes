/*
Interview Point: Multiple overloads match झाले म्हणजे नेहमी Ambiguous Error येतो असे नाही. Java अधिक specific method निवडू शकत नसेल, तेव्हाच Ambiguous Error येतो.
*/

public class Demo {

    public static void show(String x) {
    }

    public static void show(Integer x) {
    }

    public static void main(String[] args) {
        show(null);
    }
}