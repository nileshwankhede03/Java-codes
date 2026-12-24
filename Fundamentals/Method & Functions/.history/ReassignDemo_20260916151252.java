// Mutation       → Same object changes → Caller sees it
// Reassignment   → Local reference changes → Caller doesn't

// keep in mind : 
// new keyword ne object navin banel with new copy so point diffn karnar
public class ReassignDemo {
    static class Book {
        String title;

        Book(String title) {
            this.title = title;
        }
    }

    public static void replaceBook(Book myBook) {
        myBook = new Book("A Brand New Book"); // only reassigns the parameter
    }

    public static void main(String[] args) {
        Book book = new Book("Clean Code");
        replaceBook(book);
        System.out.println(book.title); // still prints Clean Code
    }
}
