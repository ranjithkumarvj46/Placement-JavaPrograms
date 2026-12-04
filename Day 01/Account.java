class Account {

    double balance;
    String log = "";

    Account(double b) {
        balance = b;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "Transfer");
    }

    void transfer(double amount, Account to, boolean sms) {
        transfer(amount, to, "SMS: " + sms);
    }

    void transfer(Account to, double amount) {
        transfer(amount, to);
    }

    void transfer(double amount, Account to, String remark) {

        if (amount <= 0 || balance < amount) {
            System.out.println("Invalid transfer");
            return;
        }

        balance -= amount;
        to.balance += amount;

        log += remark + ": " + amount + "\n";

        System.out.println("Transfer successful");
    }

    public static void main(String[] args) {

        Account a = new Account(1000);
        Account b = new Account(500);

        a.transfer(100, b);
        a.transfer(200, b, "Payment");
        a.transfer(b, 50);

        System.out.println(a.balance);
        System.out.println(b.balance);
        System.out.println(a.log);
    }
}