class Book {

    String name;
    int id;

    Book(String n) {
        this(n, 0);
    }

    Book(String n, int i) {
        name = n;
        id = i;
    }
}

class Member {

    String name;

    Member(String n) {
        name = n;
    }

    void borrow(Book b) {
        System.out.println(name + " borrowed " + b.name);
    }

    void borrow(Book b, int days) {
        System.out.println(name + " borrowed for " + days + " days");
    }

    void borrow(Book... books) {
        for (Book b : books)
            System.out.println("Borrowed: " + b.name);
    }

    long calculateFine(int days) {
        return days > 7 ? (days - 7) * 200L : 0;
    }

    long calculateFine(long milliseconds) {
        long days = milliseconds / 86400000L;
        return calculateFine((int) days);
    }

    long calculateFine(int days, boolean premium) {
        long fine = calculateFine(days);
        return premium ? fine / 2 : fine;
    }

    public static void main(String[] args) {

        Member m = new Member("Arun");

        Book b1 = new Book("Java");
        Book b2 = new Book("Python");

        m.borrow(b1);
        m.borrow(b1, 10);
        m.borrow(b1, b2); // Varargs

        System.out.println("Fine: " + m.calculateFine(10));
        System.out.println("Fine: " + m.calculateFine(10L));
        System.out.println("Premium Fine: " +
                m.calculateFine(10, true));
    }
}