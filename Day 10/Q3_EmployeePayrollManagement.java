class Employee {
    private static int nextId=1001,totalEmployees=0;
    private final int id; private String name; private double salary;
    Employee(String n,double s){id=nextId++;name=n;salary=s;totalEmployees++;}
    void display(){System.out.printf("ID: %d | Name: %s | Salary: %.2f%n",id,name,salary);}
    static int getTotalEmployees(){return totalEmployees;}
}
public class Q3_EmployeePayrollManagement {
    public static void main(String[] args){
        Employee a=new Employee("Arun",25000),b=new Employee("Priya",30000),
        c=new Employee("Karthik",28000),d=new Employee("Divya",32000),e=new Employee("Rahul",27000);
        a.display();b.display();c.display();d.display();e.display();
        System.out.println("Total employees: "+Employee.getTotalEmployees());
    }
}
