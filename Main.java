
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String FILE_PATH = "accounts.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Load accounts when application starts
        List<Account> accounts =
                FileStorage.loadAccounts(FILE_PATH);

        int choice;

        do {

            System.out.println("\n");
            System.out.println("======================================");
            System.out.println("          BANKING SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Print Statement");
            System.out.println("6. Display All Accounts");
            System.out.println("7. Exit");

            System.out.println("======================================");

            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {

                case 1:
                    createAccount(sc, accounts);
                    break;

                case 2:
                    Account depositAccount =
                            findAccount(sc, accounts);

                    if (depositAccount != null) {

                        System.out.print("Enter deposit amount: ");
                        double amount = readAmount(sc);

                        depositAccount.deposit(amount);
                    }
                    break;

                case 3:
                    Account withdrawAccount =
                            findAccount(sc, accounts);

                    if (withdrawAccount != null) {

                        System.out.print("Enter withdrawal amount: ");
                        double amount = readAmount(sc);

                        withdrawAccount.withdraw(amount);
                    }
                    break;

                case 4:
                    Account balanceAccount =
                            findAccount(sc, accounts);

                    if (balanceAccount != null) {
                        balanceAccount.checkBalance();
                    }
                    break;

                case 5:
                    Account statementAccount =
                            findAccount(sc, accounts);

                    if (statementAccount != null) {
                        statementAccount.printStatement();
                    }
                    break;

                case 6:
                    displayAccounts(accounts);
                    break;

                case 7:
                    FileStorage.saveAccounts(accounts, FILE_PATH);

                    System.out.println("\nThank you for using our bank!");
                    System.out.println("Application closed.");

                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Create account
    public static void createAccount(
            Scanner sc, List<Account> accounts) {

        System.out.println("\n========== CREATE ACCOUNT ==========");

        System.out.print("Enter account number: ");
        String accountNumber = sc.nextLine().trim();

        if (accountNumber.isEmpty()) {
            System.out.println("Account number cannot be empty!");
            return;
        }

        if (getAccount(accounts, accountNumber) != null) {
            System.out.println("Account number already exists!");
            return;
        }

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty() || name.contains(",")) {
            System.out.println("Invalid account holder name!");
            return;
        }

        System.out.print("Enter opening balance: ");
        double balance = readAmount(sc);

        if (!Double.isFinite(balance) || balance < 0) {
            System.out.println("Invalid opening balance!");
            return;
        }

        Account account =
                new Account(accountNumber, name, balance);

        accounts.add(account);

        System.out.println("\nAccount created successfully!");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.printf("Opening Balance: Rs. %.2f%n", balance);
    }

    // Find account
    public static Account findAccount(
            Scanner sc, List<Account> accounts) {

        System.out.print("Enter account number: ");

        String accountNumber = sc.nextLine().trim();

        Account account = getAccount(accounts, accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
        }

        return account;
    }

    // Search account in list
    private static Account getAccount(
            List<Account> accounts, String accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    // Read integer input
    private static int readInt(Scanner sc) {

        while (!sc.hasNextInt()) {

            System.out.println("Please enter a valid number!");
            sc.next();

            System.out.print("Enter your choice: ");
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    // Read amount
    private static double readAmount(Scanner sc) {

        while (!sc.hasNextDouble()) {

            System.out.println("Please enter a valid amount!");
            sc.next();

            System.out.print("Enter amount: ");
        }

        double amount = sc.nextDouble();
        sc.nextLine();

        return amount;
    }

    // Display all accounts
    public static void displayAccounts(List<Account> accounts) {

        System.out.println("\n========== ALL ACCOUNTS ==========");

        if (accounts.isEmpty()) {

            System.out.println("No accounts available.");
            return;
        }

        for (Account account : accounts) {

            System.out.println("----------------------------------");

            System.out.println(
                    "Account Number: " +
                    account.getAccountNumber()
            );

            System.out.println(
                    "Account Holder: " +
                    account.getName()
            );

            System.out.printf(
                    "Balance: Rs. %.2f%n",
                    account.getBalance()
            );
        }

        System.out.println("----------------------------------");
    }
}
