class Product {
    private int id; private String name; private double price;
    private static double taxPercentage=18.0;
    Product(int i,String n,double p){id=i;name=n;price=p;}
    static void setTaxPercentage(double t){if(t>=0)taxPercentage=t;}
    static double calculateFinalPrice(double p){return p+p*taxPercentage/100;}
    void display(){System.out.printf("%d | %s | Base: Rs. %.2f | Tax: %.2f%% | Final: Rs. %.2f%n",
        id,name,price,taxPercentage,calculateFinalPrice(price));}
}
public class Q10_ProductInventoryManagement {
    public static void main(String[] args){
        Product a=new Product(101,"Keyboard",1000),b=new Product(102,"Mouse",500),c=new Product(103,"Monitor",8000);
        System.out.println("Initial tax: 18%");a.display();b.display();c.display();
        Product.setTaxPercentage(12);
        System.out.println("\nRevised tax: 12%");a.display();b.display();c.display();
        System.out.printf("Final price for Rs. 2000: Rs. %.2f%n",Product.calculateFinalPrice(2000));
    }
}
