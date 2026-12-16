
import java.util.ArrayList;

class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    LibraryItem() {
        id = 0;
        title = "Unknown";
        year = 0;
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem item) {
        id = item.id;
        title = item.title;
        year = item.year;
        count++;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        isRestricted = restricted;
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issue, String publisher) {
        super(id, title, year);
        issueNumber = issue;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();

        Book b1 = new Book(101, "Java Programming",
                          2024, "James", 500);

        Book b2 = new Book(b1);

        ReferenceBook r1 = new ReferenceBook(
            102, "Computer Science", 2023,
            "Robert", 800, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Tech World", 2025, 10, "ABC Publications"
        );

        items.add(b1);
        items.add(b2);
        items.add(r1);
        items.add(m1);

        System.out.println("LIBRARY MANAGEMENT SYSTEM");

        for (LibraryItem item : items) {
            System.out.println("\n--------------------");

            item.display();

            if (item instanceof ReferenceBook) {
                System.out.println("Cannot be borrowed.");
                System.out.println("Late Fee: ₹0");
            } else {
                System.out.println("Late Fee for 5 days: ₹"
                                   + item.lateFee(5));
            }
        }

        System.out.println("\nTotal Library Items Created: "
                           + LibraryItem.count);
    }
}
