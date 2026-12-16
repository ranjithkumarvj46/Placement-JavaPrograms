
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;
    String department;

    Student(String name, int age, int roll, String dept) {
        super(name, age);
        rollNo = roll;
        department = dept;
    }

    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int roll,
                    String dept, double cgpa, String thesis) {
        super(name, age, roll, dept);
        this.cgpa = cgpa;
        thesisTitle = thesis;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Result: " + result());
        System.out.println("----------------");
    }
}

public class StudentResult {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Arun", 23, 101, "CSE", 9.2, "AI"
        );

        GraduateStudent s2 = new GraduateStudent(
            "Bala", 24, 102, "IT", 7.5, "Cloud Computing"
        );

        GraduateStudent s3 = new GraduateStudent(
            "Kumar", 25, 103, "ECE", 6.2, "Robotics"
        );

        s1.display();
        s2.display();
        s3.display();
    }
}