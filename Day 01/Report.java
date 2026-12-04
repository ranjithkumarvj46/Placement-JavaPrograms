class Report {

    String title, author, format, colour;
    int pages;

    Report(String t) {
        this(t, "Unknown", 1, "PDF", "Black");
    }

    Report(String t, String a, int p) {
        this(t, a, p, "PDF", "Black");
    }

    Report(String t, String a, int p, String f, String c) {
        title = t;
        author = a;
        pages = p;
        format = f;
        colour = c;
    }

    static Report quick(String t) {
        return new Report(t);
    }

    static Report full(String t, String a, int p) {
        return new Report(t, a, p);
    }

    static class Builder {
        String title, author = "Unknown";
        int pages = 1;
        String format = "PDF", colour = "Black";

        Builder(String t) {
            title = t;
        }

        Builder author(String a) {
            author = a;
            return this;
        }

        Builder pages(int p) {
            pages = p;
            return this;
        }

        Report build() {
            return new Report(title, author, pages, format, colour);
        }
    }

    void display() {
        System.out.println(title + " " + author + " " + pages);
    }

    public static void main(String[] args) {

        Report r1 = new Report("Java", "Arun", 20);
        Report r2 = Report.full("Java", "Arun", 20);
        Report r3 = new Builder("Java").author("Arun").pages(20).build();

        r1.display();
        r2.display();
        r3.display();
    }
}

/*
Builder is best when there are many optional fields.
It makes the code readable and avoids too many constructors.
*/