
class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    Vehicle(String r, String b, double rent) {
        this.regNo = r;
        this.brand = b;
        this.rent = rent;
        System.out.println("Vehicle parameterized constructor");
    }

    Vehicle(Vehicle v) {
        this(v.regNo, v.brand, v.rent);
        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car default constructor");
    }

    Car(String r, String b, double rent, int seats, boolean ac) {
        super(r, b, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car parameterized constructor");
    }

    Car(Car c) {
        super(c);
        seats = c.seats;
        ac = c.ac;
        System.out.println("Car copy constructor");
    }

    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total += total * 0.10;
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        System.out.println("\nCopied Car:");
        Car c2 = new Car(c1);

        System.out.println("\nPlaceholder Car:");
        Car c3 = new Car();

        System.out.println("\nCar Details:");
        c1.display(5);
    }
}

/*
Answer:
When a Car is created, the Vehicle constructor runs first.
Reason: Java calls the parent constructor using super()
before executing the child constructor.
*/