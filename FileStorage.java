
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FileStorage {

    // Save accounts into file
    public static void saveAccounts(List<Account> accounts, String path) {

        try (BufferedWriter writer =
                     Files.newBufferedWriter(Paths.get(path))) {

            for (Account account : accounts) {

                writer.write(
                        account.getAccountNumber() + "," +
                        account.getName() + "," +
                        account.getBalance()
                );

                writer.newLine();
            }

            System.out.println("Accounts saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    // Load accounts from file
    public static List<Account> loadAccounts(String path) {

        List<Account> accounts = new ArrayList<>();

        Path filePath = Paths.get(path);

        if (!Files.exists(filePath)) {

            System.out.println("No existing account file found.");
            System.out.println("Starting with zero accounts.");

            return accounts;
        }

        try (BufferedReader reader =
                     Files.newBufferedReader(filePath)) {

            String line;

            Set<String> accountNumbers = new HashSet<>();

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    throw new IllegalArgumentException(
                            "Empty account record found."
                    );
                }

                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    throw new IllegalArgumentException(
                            "Invalid account record: " + line
                    );
                }

                String accountNumber = data[0].trim();
                String name = data[1].trim();

                if (accountNumber.isEmpty() ||
                        name.isEmpty() ||
                        name.contains(",")) {

                    throw new IllegalArgumentException(
                            "Invalid account details."
                    );
                }

                if (!accountNumbers.add(accountNumber)) {
                    throw new IllegalArgumentException(
                            "Duplicate account number found."
                    );
                }

                double balance = Double.parseDouble(data[2].trim());

                if (!Double.isFinite(balance) || balance < 0) {
                    throw new IllegalArgumentException(
                            "Invalid account balance."
                    );
                }

                Account account =
                        new Account(accountNumber, name, balance);

                accounts.add(account);
            }

            System.out.println("Accounts loaded successfully!");
            System.out.println("Total Accounts: " + accounts.size());

        } catch (Exception e) {

            System.out.println("Error reading account file: " + e.getMessage());
            System.out.println("Starting with zero accounts.");

            accounts.clear();
        }

        return accounts;
    }
}
