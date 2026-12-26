class RentalVehicle {
    private String registrationNumber,vehicleType; private static int totalVehicles=0;
    RentalVehicle(String n,String t){registrationNumber=n;vehicleType=t;totalVehicles++;}
    void display(){System.out.println(registrationNumber+" | Category: "+vehicleType);}
    static int getTotalVehicles(){return totalVehicles;}
    static boolean sameCategory(RentalVehicle a,RentalVehicle b){
        return a!=null&&b!=null&&a.vehicleType.equalsIgnoreCase(b.vehicleType);}
}
public class Q7_VehicleRentalManagement {
    public static void main(String[] args){
        RentalVehicle a=new RentalVehicle("TN01AB1234","Car"),
        b=new RentalVehicle("TN02CD5678","Bike"),c=new RentalVehicle("TN03EF9012","Car");
        a.display();b.display();c.display();
        System.out.println("Total vehicles: "+RentalVehicle.getTotalVehicles());
        System.out.println("a and b same category? "+RentalVehicle.sameCategory(a,b));
        System.out.println("a and c same category? "+RentalVehicle.sameCategory(a,c));
    }
}
