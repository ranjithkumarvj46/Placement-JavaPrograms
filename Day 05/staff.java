
import java.util.ArrayList;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Pay: ₹" + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String spec, double fee, int patients) {
        super(id, name, salary);
        specialization = spec;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + fee * patients;
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int ward) {
        super(id, name, salary);
        this.shift = shift;
        wardNumber = ward;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }
        return salary;
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int cert) {
        super(id, name, salary);
        labName = lab;
        certifications = cert;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(1, "Arun", 50000,
                                 "Cardiology", 500, 10));

        staffList.add(new Nurse(2, "Bala", 25000,
                                "Night", 5));

        staffList.add(new Technician(3, "Kumar", 30000,
                                     "Blood Lab", 3));

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staffList) {
            System.out.println("\n----------------");
            s.display();
        }
    }
}
