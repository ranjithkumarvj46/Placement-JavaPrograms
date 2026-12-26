class Student {
    private int id; private String name;
    private static int totalRegistrations = 0;
    Student(int id, String name) { this.id=id; this.name=name; totalRegistrations++; }
    void display() { System.out.println("Student ID: "+id+", Name: "+name); }
    static int getTotalRegistrations() { return totalRegistrations; }
}
public class Q1_UniversityStudentRegistration {
    public static void main(String[] args) {
        Student a=new Student(101,"Arun"), b=new Student(102,"Priya"),
                c=new Student(103,"Kumar"), d=new Student(104,"Divya");
        a.display(); b.display(); c.display(); d.display();
        System.out.println("Total registrations: "+Student.getTotalRegistrations());
    }
}
