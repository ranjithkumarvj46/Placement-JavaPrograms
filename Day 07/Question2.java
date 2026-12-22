class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int number, double amount) {
        accountNumber = number;
        balance = amount;
    }

    protected double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance");
        }
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int number, double amount) {
        super(number, amount);
    }

    // Valid: protected -> public increases accessibility.
    @Override
    public double withdraw(double amount) {
        if (amount > 0 && balance - amount >= 5000) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal rejected: minimum balance of Rs.5000 required");
        }
        return balance;
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int number, double amount) {
        super(number, amount);
    }

    @Override
    public double withdraw(double amount) {
        if (amount > 0 && amount <= balance + 50000) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal rejected: overdraft limit exceeded");
        }
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(int number, double amount) {
        super(number, amount);
    }

    @Override
    public double withdraw(double amount) {
        // Assumption: senior citizen can withdraw up to Rs.2,000
        // beyond the available balance.
        if (amount > 0 && amount <= balance + 2000) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal rejected: additional Rs.2000 benefit exceeded");
        }
        return balance;
    }
}

public class Question2 {
    public static void main(String[] args) {
        BankAccount account;

        account = new SavingsAccount(101, 20000);
        System.out.println("Savings remaining balance: " + account.withdraw(10000));

        account = new CurrentAccount(102, 10000);
        System.out.println("Current remaining balance: " + account.withdraw(30000));

        account = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior citizen remaining balance: " + account.withdraw(16000));
    }
}

/*
OVERRIDING RULE ANALYSIS:
1. Parent double return, child int return: invalid for primitive return types.
2. Parent throws IOException, child throws Exception: invalid because
   Exception is broader than IOException (checked exception).
   Child may omit the exception or throw IOException / a subclass of it.
3. Parent protected, child public: valid; accessibility is increased.
4. Parent parameter double, child parameter int: not overriding.
   It is a different overload. The parameter list must match.

The invalid examples are explained in comments rather than included as
active code, so this file compiles successfully.
*/
