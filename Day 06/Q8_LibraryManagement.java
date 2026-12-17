class Book {
    String isbn;
    String title;
    String author;
    static int count = 0;

    static {
        System.out.println("Library System Ready");
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        count++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    static void totalBooks() {
        System.out.println("Total Books: " + count);
    }
}

public class Q8_LibraryManagement {
    public static void main(String[] args) {
        Book b1 = new Book("101", "Java", "James");
        Book b2 = new Book("102", "Python", "Guido");
        Book b3 = new Book("103", "C++", "Bjarne");

        b1.display();
        b2.display();
        b3.display();
        Book.totalBooks();
    }
}
