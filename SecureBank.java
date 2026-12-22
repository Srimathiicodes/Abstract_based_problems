
abstract class BankAccount {

    final int accountNumber;
    final double MIN_BALANCE = 1000;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class SecureBank {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(101, 5000);
        CurrentAccount c = new CurrentAccount(102, 3000);

        s.deposit(1000);
        s.withdraw(2000);
        s.displayBalance();

        System.out.println();

        c.deposit(2000);
        c.withdraw(4000);
        c.displayBalance();
    }
}
