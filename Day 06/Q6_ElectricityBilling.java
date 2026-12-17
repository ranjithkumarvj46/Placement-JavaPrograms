class Consumer {
    int consumerNo;
    int units;
    static double rate = 5.50;

    Consumer(int consumerNo, int units) {
        this.consumerNo = consumerNo;
        this.units = units;
    }

    static void changeRate(double r) {
        rate = r;
    }

    static double calculateBill(int units) {
        return units * rate;
    }

    void display() {
        System.out.println("Consumer No: " + consumerNo);
        System.out.println("Units: " + units);
        System.out.println("Bill: Rs. " + calculateBill(units));
    }
}

public class Q6_ElectricityBilling {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 300);

        System.out.println("Old Rate:");
        c1.display();
        c2.display();
        c3.display();

        Consumer.changeRate(7.0);

        System.out.println("\\nNew Rate:");
        c1.display();
        c2.display();
        c3.display();
    }
}
