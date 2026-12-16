
class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0;
    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double salary,
            double bonus, int teamSize) {
        super(id, name, salary);
        this.bonusPercentage = bonus;
        this.teamSize = teamSize;
    }

    double totalSalary() {
        return basicSalary + (basicSalary * bonusPercentage / 100);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary());
    }
}

public class Employee {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Ravi", 50000, 20, 10);
        Manager m2 = new Manager();

        System.out.println("Full Details:");
        m1.display();

        System.out.println("\nEmpty Manager:");
        m2.display();
    }
}