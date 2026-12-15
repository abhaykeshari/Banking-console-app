
import java.util.ArrayList;
import java.util.List;

public class Account {

    private String accountNumber;
    private String name;
    private double balance;

    private List<Transaction> transactions;

    public Account(String accountNumber, String name, double balance) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;

        this.transactions = new ArrayList<>();
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        double newBalance = balance + amount;

        if (!Double.isFinite(newBalance)) {
            System.out.println("Transaction exceeds supported balance!");
            return;
        }

        balance = newBalance;

        transactions.add(
                new Transaction(TransactionType.DEPOSIT, amount)
        );

        System.out.println("Money deposited successfully!");
        System.out.printf("Updated Balance: Rs. %.2f%n", balance);
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= amount;

        transactions.add(
                new Transaction(TransactionType.WITHDRAWAL, amount)
        );

        System.out.println("Money withdrawn successfully!");
        System.out.printf("Updated Balance: Rs. %.2f%n", balance);
    }

    // Check balance
    public void checkBalance() {

        System.out.println("\n========== ACCOUNT BALANCE ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
        System.out.println("=====================================");
    }

    // Print transaction statement
    public void printStatement() {

        System.out.println("\n========== TRANSACTION STATEMENT ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);

        System.out.println("-------------------------------------------");
        System.out.printf("%-12s | %-15s | %s%n",
                "TYPE", "AMOUNT", "DATE & TIME");
        System.out.println("-------------------------------------------");

        if (transactions.isEmpty()) {

            System.out.println("No transactions available.");

        } else {

            // ArrayList maintains insertion order.
            // Therefore, transactions print oldest to newest.
            for (Transaction transaction : transactions) {
                System.out.println(transaction);
            }
        }

        System.out.println("-------------------------------------------");
        System.out.printf("Current Balance: Rs. %.2f%n", balance);
        System.out.println("===========================================");
    }
}
