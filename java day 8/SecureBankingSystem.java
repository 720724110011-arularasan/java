abstract class BankAccount {
    static final double MINIMUM_BALANCE = 1000.0;
    private final String accountNumber;
    protected double balance;

    BankAccount(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account: " + accountNumber);
        System.out.printf("Balance: %.2f%n", balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful.");
        } else {
            System.out.println("Withdrawal denied: minimum balance must be maintained.");
        }
    }
}

class CurrentAccount extends BankAccount {
    private final double overdraftLimit = 5000.0;

    CurrentAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= -overdraftLimit) {
            balance -= amount;
            System.out.println("Current account withdrawal successful.");
        } else {
            System.out.println("Withdrawal denied: overdraft limit exceeded.");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("SA1001", 10000);
        BankAccount current = new CurrentAccount("CA2001", 3000);

        savings.deposit(2000);
        savings.withdraw(4000);
        savings.displayBalance();

        System.out.println();
        current.withdraw(6000);
        current.displayBalance();

        System.out.println("Fixed minimum balance: " + BankAccount.MINIMUM_BALANCE);
    }
}
