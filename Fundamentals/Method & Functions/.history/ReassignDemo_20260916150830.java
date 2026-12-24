public class ReassignDemo {
    static class Book {
        String title;

        Book(String title) {
            this.title = title;
        }
    }

    public static void replaceBook(Book myBook) {
        myBook = new Book("null")
    }

    public static void main(String[] args) {
        Book book = new Book("Clean Code");
    }
}
