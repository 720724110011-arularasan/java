class Account {
    int accountNumber;
    double balance;
    static double annualInterestRate = 6.0;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account: " + accountNumber + ", Balance: Rs." + balance);
    }

    static double calculateInterest(Account account) {
        return account.balance * annualInterestRate / 100;
    }
}

public class Q2_BankAccount {
    public static void main(String[] args) {
        Account a1 = new Account(1001, 10000);
        Account a2 = new Account(1002, 20000);

        System.out.println("Interest rate: " + Account.annualInterestRate + "%");
        System.out.println("Account 1001 interest: Rs." + Account.calculateInterest(a1));
        System.out.println("Account 1002 interest: Rs." + Account.calculateInterest(a2));

        Account.annualInterestRate = 7.5;
        System.out.println("\\nRevised interest rate: " + Account.annualInterestRate + "%");
        System.out.println("Account 1001 interest: Rs." + Account.calculateInterest(a1));
        System.out.println("Account 1002 interest: Rs." + Account.calculateInterest(a2));
    }
}
