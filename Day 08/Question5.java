class Vehicle {
    protected void startEngine() {
        System.out.println("Vehicle started");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle service completed");
    }
}

class PetrolCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Petrol engine started");
    }

    @Override
    public double calculateMileage() {
        return 18.5; // km/litre
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 6.5; // km/kWh
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Petrol engine and electric motor ready");
    }

    @Override
    public double calculateMileage() {
        return 25.0; // illustrative mileage value
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class Question5 {
    public static void main(String[] args) {
        Vehicle vehicle;

        vehicle = new PetrolCar();
        vehicle.startEngine();
        System.out.println("Mileage: " + vehicle.calculateMileage());
        vehicle.displayVehicleDetails();
        vehicle.serviceVehicle();

        System.out.println();

        vehicle = new ElectricCar();
        vehicle.startEngine();
        System.out.println("Mileage: " + vehicle.calculateMileage());
        vehicle.displayVehicleDetails();

        System.out.println();

        vehicle = new HybridCar();
        vehicle.startEngine();
        System.out.println("Mileage: " + vehicle.calculateMileage());
        vehicle.displayVehicleDetails();
    }
}

/*
PROPOSED CHANGES:
1. protected startEngine() -> private startEngine(): INVALID.
   An overriding method cannot reduce accessibility.
2. protected calculateMileage() -> public calculateMileage(): VALID.
   Accessibility can be increased.
3. public displayVehicleDetails() -> protected displayVehicleDetails(): INVALID.
   Public accessibility cannot be reduced.
4. public final serviceVehicle() -> public serviceVehicle(): INVALID.
   A final method cannot be overridden at all.

The valid implementation above keeps startEngine() and calculateMileage()
public in the child classes and does not override serviceVehicle().
*/
