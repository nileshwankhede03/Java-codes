public class BookFactory {

    public static class Book {
        String title;

        Book(String title) {
            this.title = title;
        }
    }

    public static Book createBook(String title) {
        return new Book(title);
    }

    public static void main(String[] args) {
        Book b1 = createBook("Clean Code");
        Book b2 = b1; // b2 now refers to the exact same object as b1

        b2.title = "Refactoring";
        System.out.println(b1.title); // prints Refactoring, not Clean Code

    }
}
