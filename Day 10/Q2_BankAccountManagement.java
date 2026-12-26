class SavingsAccount {
    private String accountNumber; private double balance;
    private static double annualInterestRate=6.0;
    SavingsAccount(String n,double b){accountNumber=n;balance=b;}
    static void setAnnualInterestRate(double r){if(r>=0)annualInterestRate=r;}
    static double calculateInterest(double amount){return amount*annualInterestRate/100;}
    void display(){System.out.printf("%s | Balance: %.2f | Interest (%.2f%%): %.2f%n",
        accountNumber,balance,annualInterestRate,calculateInterest(balance));}
}
public class Q2_BankAccountManagement {
    public static void main(String[] args){
        SavingsAccount a=new SavingsAccount("SB1001",10000),b=new SavingsAccount("SB1002",25000);
        System.out.println("Initial rate: 6%");a.display();b.display();
        SavingsAccount.setAnnualInterestRate(7.5);
        System.out.println("Revised rate: 7.5%");a.display();b.display();
        SavingsAccount c=new SavingsAccount("SB1003",15000);c.display();
        System.out.printf("Interest on 5000: %.2f%n",SavingsAccount.calculateInterest(5000));
    }
}
