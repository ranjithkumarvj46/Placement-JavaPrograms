class Product {
    int id;
    String name;
    double price;
    static double tax = 18.0;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    static void changeTax(double t) {
        tax = t;
    }

    static double finalPrice(double price) {
        return price + (price * tax / 100);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + finalPrice(price));
    }
}

public class Q10_ProductInventory {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Tablet", 15000);

        System.out.println("Before Tax Change:");
        p1.display();
        p2.display();
        p3.display();

        Product.changeTax(12);

        System.out.println("\\nAfter Tax Change:");
        p1.display();
        p2.display();
        p3.display();
    }
}
