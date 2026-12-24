public class MutateDemo {
    static class Book {
        String title;

        Book(String title) {
            this.title = title;
        }
    }

    public static void renameBook(Book myBook) {
        myBook.title = "Refactoring"; // mutates the shared object's field
    }

    public static void main(String[] args) {
        Book book = new Book("Clean Code");
        renameBook(book);
        System.out.println(book.title); // prints Refactoring
    }
}
