class ElectricityConsumer {
    private String consumerNumber; private double units;
    private static double pricePerUnit=5.50;
    ElectricityConsumer(String n,double u){consumerNumber=n;units=u;}
    static void setPricePerUnit(double r){if(r>=0)pricePerUnit=r;}
    static double calculateBill(double u){return u>=0?u*pricePerUnit:0;}
    void displayBill(){System.out.printf("%s | Units: %.2f | Rate: Rs. %.2f | Bill: Rs. %.2f%n",
        consumerNumber,units,pricePerUnit,calculateBill(units));}
}
public class Q6_ElectricityBillingSystem {
    public static void main(String[] args){
        ElectricityConsumer a=new ElectricityConsumer("EB101",120),b=new ElectricityConsumer("EB102",250);
        System.out.println("Initial rate Rs. 5.50");a.displayBill();b.displayBill();
        ElectricityConsumer.setPricePerUnit(6.25);
        System.out.println("Revised rate Rs. 6.25");a.displayBill();b.displayBill();
        System.out.printf("Bill for 80 units: Rs. %.2f%n",ElectricityConsumer.calculateBill(80));
    }
}
