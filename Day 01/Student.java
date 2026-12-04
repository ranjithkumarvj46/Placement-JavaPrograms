class Student {

    int rollNo;
    String name, course, email;
    double fees;

    Student(int r, String n) {
        this(r, n, "General", 50000, r + "@gmail.com");
    }

    Student(int r, String n, String c) {
        this(r, n, c, 50000, r + "@gmail.com");
    }

    Student(int r, String n, String c, double f) {
        this(r, n, c, f, r + "@gmail.com");
    }

    Student(int r, String n, String c, double f, String e) {
        rollNo = r;
        name = n;
        course = c;
        fees = f;
        email = e;
    }

    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {
        System.out.println(rollNo + " " + name + " " +
                course + " " + fees + " " + email);
    }

    public static void main(String[] args) {

        Student s1 = new Student(1, "Arun");
        Student s2 = new Student(2, "Bala", "Java");
        Student s3 = new Student(3, "Ravi", "Python", 40000);
        Student s4 = new Student(4, "Kumar", "C", 30000, "k@gmail.com");

        Student s5 = new Student(s2);

        s2.name = "Changed";

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();
    }
}