class Vehicle {

    static {
        System.out.println("Vehicle static block");
    }

    {
        System.out.println("Vehicle instance block");
    }

    Vehicle(String name) {
        System.out.println("Vehicle constructor");
        describe();
    }

    void describe() {
        System.out.println("Vehicle");
    }
}

class Car extends Vehicle {

    static {
        System.out.println("Car static block");
    }

    int wheels = 4;

    {
        System.out.println("Car instance block");
    }

    Car() {
        this(4);
        System.out.println("Car no-arg constructor");
    }

    Car(int n) {
        super("Generic");
        System.out.println("Car parameter constructor");
    }

    @Override
    void describe() {
        System.out.println("Car wheels: " + wheels);
    }

    public static void main(String[] args) {
        new Car();
        System.out.println("Second object");
        new Car();
    }
}