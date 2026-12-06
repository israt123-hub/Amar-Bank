package util;

import model.Account;
import model.LoanAccount;
import model.SavingsAccount;

import java.io.*;
import java.util.ArrayList;

public class CSVHandler {

    private static final String FILE_NAME = "src/data/accounts.csv";

    // Save all accounts to CSV
    public static void saveAccounts(ArrayList<Account> accounts) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            // CSV Header
            writer.println("Type,AccountNo,Name,Phone,Branch,Balance,LoanLimit,AmountDue");

            for (Account account : accounts) {
                writer.println(account.toString());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load accounts from CSV
    public static ArrayList<Account> loadAccounts() {

        ArrayList<Account> accounts = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return accounts;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String type = data[0];
                String accountNo = data[1];
                String name = data[2];
                String phone = data[3];
                String branch = data[4];
                double balance = Double.parseDouble(data[5]);

                if (type.equalsIgnoreCase("Savings")) {

                    SavingsAccount savings = new SavingsAccount(
                            accountNo,
                            name,
                            branch,
                            phone,
                            balance
                    );

                    accounts.add(savings);

                } else if (type.equalsIgnoreCase("Loan")) {

                    double loanLimit = Double.parseDouble(data[6]);
                    double amountDue = Double.parseDouble(data[7]);

                    LoanAccount loan = new LoanAccount(
                            accountNo,
                            name,
                            branch,
                            phone,
                            balance,
                            loanLimit,
                            amountDue
                    );

                    accounts.add(loan);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return accounts;
    }
}