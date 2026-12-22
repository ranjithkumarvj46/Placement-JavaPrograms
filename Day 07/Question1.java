class Employee {
    int employeeId;
    String employeeName;

    Employee(int id, String name) {
        employeeId = id;
        employeeName = name;
    }

    protected double calculateSalary() {
        return 0.0;
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    // Valid: protected (parent) -> public (child) increases accessibility.
    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.20) + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    public double calculateSalary() {
        return 12000.0;
    }
}

public class Question1 {
    public static void main(String[] args) {
        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Employee Salary: " + e.calculateSalary());

        e = new ContractEmployee(102, "Bala", 20, 500);
        System.out.println("Contract Employee Salary: " + e.calculateSalary());

        e = new Intern(103, "Kumar");
        System.out.println("Intern Stipend: " + e.calculateSalary());
    }
}

/*
OVERRIDING RULES:
1. A child method cannot reduce accessibility.
2. Parent protected -> child public is valid.
3. Parent protected -> child private is invalid.
4. The child method must have a compatible return type and same parameters.
*/
