// ============================================
// Bank Account System
// By: [اسمك هنا]
// Description: Simple banking system with deposit, withdraw, and balance check
// ============================================

import java.util.ArrayList;
import java.util.Scanner;

// ---- BankAccount Class ----
class BankAccount {
    private String ownerName;
    private double balance;
    private ArrayList<String> transactionHistory;

    public BankAccount(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: $" + initialBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive!");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: $" + amount + " | Balance: $" + balance);
        System.out.println("Successfully deposited $" + amount);
        System.out.println("New balance: $" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive!");
            return;
        }
        if (amount > balance) {
            System.out.println("Error: Insufficient funds! Your balance is $" + balance);
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdrew: $" + amount + " | Balance: $" + balance);
        System.out.println("Successfully withdrew $" + amount);
        System.out.println("New balance: $" + balance);
    }

    public void getBalance() {
        System.out.println("Account Owner: " + ownerName);
        System.out.println("Current Balance: $" + balance);
    }

    public void printHistory() {
        System.out.println("\n--- Transaction History for " + ownerName + " ---");
        for (String transaction : transactionHistory) {
            System.out.println("• " + transaction);
        }
    }

    public String getOwnerName() {
        return ownerName;
    }
}

// ---- Main Class ----
public class BankSystem {

    public static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("         BANK ACCOUNT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. View Transaction History");
        System.out.println("5. Exit");
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Bank System!");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter initial balance: $");
        double initialBalance = scanner.nextDouble();

        BankAccount account = new BankAccount(name, initialBalance);
        System.out.println("\nAccount created successfully for " + name + "!");

        while (true) {
            printMenu();
            System.out.print("Choose an option (1-5): ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    account.getBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: $");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 4:
                    account.printHistory();
                    break;

                case 5:
                    System.out.println("Thank you for using our Bank System. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please choose 1-5.");
            }
        }
    }
}
