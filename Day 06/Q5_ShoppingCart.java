class Customer {
    String name;
    int products;
    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
        products = 0;
    }

    void addProduct(int n) {
        products += n;
        totalProducts += n;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Cart Products: " + products);
    }

    static void showTotal() {
        System.out.println("Total Products: " + totalProducts);
    }
}

public class Q5_ShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer("Ravi");
        Customer c2 = new Customer("Arun");
        Customer c3 = new Customer("Kumar");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();
        Customer.showTotal();
    }
}
