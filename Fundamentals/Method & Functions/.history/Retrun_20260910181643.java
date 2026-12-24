
class Book {
    String title;
}

public class Retrun {
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Not allowed");
            return; // कोणतीही value return करत नाही. तो फक्त method लगेच stop करतो.
        }

        System.out.println("Allowed");
    }

    // Implicit Widening Example
    // Java काही compatible conversions automatically करू शकतो.

    static double getValue() {
        return 10;
    }

    // 10 → int
    // ↓
    // Automatically widened
    // ↓
    // 10.0 → double
    // म्हणून हे valid आहे. ✅

    static Book getBook() {
        Book book = new Book();

        book.title = "Java Basics";

        return book;
    }

    // book
    // ↓
    // Book object चा reference
    // ↓
    // Caller कडे return

    public static void main(String[] args) {
        checkAge(3);

        System.out.println("Widening example : " + getValue());

        Book book = getBook();

        System.out.println(book.title);
        // System.out.println(getBook().title);
    }
}
