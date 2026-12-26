class ShoppingCart {
    private String customer; private int count; private static int totalProducts=0;
    ShoppingCart(String c){customer=c;}
    void addProducts(int n){if(n>0){count+=n;totalProducts+=n;}}
    void display(){System.out.println(customer+" cart: "+count+" products");}
    static int getTotalProducts(){return totalProducts;}
}
public class Q5_OnlineShoppingCartSystem {
    public static void main(String[] args){
        ShoppingCart a=new ShoppingCart("Arun"),b=new ShoppingCart("Priya"),c=new ShoppingCart("Kumar");
        a.addProducts(3);b.addProducts(5);c.addProducts(2);
        a.display();b.display();c.display();
        System.out.println("Total products in all carts: "+ShoppingCart.getTotalProducts());
    }
}
