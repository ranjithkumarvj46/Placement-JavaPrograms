
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int no, String name, double bal) {
        accountNumber = no;
        holderName = name;
        balance = bal;
    }

    BankAccount(BankAccount b) {
        accountNumber = b.accountNumber;
        holderName = b.holderName;
        balance = b.balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(int no, String name, double bal,
                   double rate, double min) {
        super(no, name, bal);
        interestRate = rate;
        minimumBalance = min;
    }

    // Copy constructor
    SavingsAccount(BankAccount b, double rate, double min) {
        super(b);
        interestRate = rate;
        minimumBalance = min;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    void creditInterest() {
        balance += balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        BankAccount b = new BankAccount(101, "Arun", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 3000);

        s.withdraw(4000);
        s.withdraw(5000);

        s.creditInterest();
        s.display();
    }
}