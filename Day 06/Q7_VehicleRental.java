class Vehicle {
    String regNo;
    String type;
    static int count = 0;

    Vehicle(String regNo, String type) {
        this.regNo = regNo;
        this.type = type;
        count++;
    }

    void display() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Vehicle Type: " + type);
    }

    static void compare(Vehicle v1, Vehicle v2) {
        if (v1.type.equals(v2.type)) {
            System.out.println("Same Category");
        } else {
            System.out.println("Different Category");
        }
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }
}

public class Q7_VehicleRental {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9876", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.totalVehicles();
        Vehicle.compare(v1, v3);
        Vehicle.compare(v1, v2);
    }
}
