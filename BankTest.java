import java.util.Scanner;

abstract class BankAccount {
    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid withdrawal amount");
        }
    }

    abstract void calculateInterest();

    void displayBalance() {
        System.out.println("Final Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }

    void calculateInterest() {
        double interest = balance * 0.04;
        balance += interest;
        System.out.println("Savings Interest Added: " + interest);
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(double balance) {
        super(balance);
    }

    void calculateInterest() {
        double interest = balance * 0.02;
        balance += interest;
        System.out.println("Current Interest Added: " + interest);
    }
}

public class BankTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int choice = sc.nextInt();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        BankAccount account;

        if (choice == 1) {
            account = new SavingsAccount(balance);
        } else {
            account = new CurrentAccount(balance);
        }

        System.out.println("Choose Operation:");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        int op = sc.nextInt();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        if (op == 1) {
            account.deposit(amount);
        } else {
            account.withdraw(amount);
        }

        account.calculateInterest();
        account.displayBalance();
    }
}
