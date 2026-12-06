package controller;

import model.Account;
import util.CSVHandler;
import java.util.ArrayList;

public class BankManagement {

    private ArrayList<Account> accounts;

    public BankManagement() {
        accounts = CSVHandler.loadAccounts();
    }

    // Return all accounts
    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    // Add a new account
    public boolean addAccount(Account account) {

        if (findAccount(account.getAccountNumber()) != null) {
            return false; // Duplicate account number
        }

        accounts.add(account);
        CSVHandler.saveAccounts(accounts);
        return true;
    }

    // Find account by account number
    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return account;
            }

        }

        return null;
    }

    // Deposit
    public boolean deposit(String accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null || amount <= 0)
            return false;

        account.deposit(amount);

        CSVHandler.saveAccounts(accounts);

        return true;
    }

    // Withdraw
    public boolean withdraw(String accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null || amount <= 0)
            return false;

        double oldBalance = account.getBalance();

        account.withdraw(amount);

        if (account.getBalance() == oldBalance &&
                !(account instanceof model.LoanAccount)) {

            return false;
        }

        CSVHandler.saveAccounts(accounts);

        return true;
    }

    // Transfer
    public boolean transfer(String fromAccount,
                            String toAccount,
                            double amount) {

        Account sender = findAccount(fromAccount);
        Account receiver = findAccount(toAccount);

        if (sender == null || receiver == null) {
            return false;
        }

        boolean success = sender.transferFunds(receiver, amount);

        if (success) {
            CSVHandler.saveAccounts(accounts);
        }

        return success;
    }

    // Update phone number
    public boolean updatePhone(String accountNumber,
                               String newPhone) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        account.updatePhone(newPhone);

        CSVHandler.saveAccounts(accounts);

        return true;
    }

    // Shift branch
    public boolean shiftBranch(String accountNumber,
                               String newBranch) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        account.shiftBranch(newBranch);

        CSVHandler.saveAccounts(accounts);

        return true;
    }

    // Delete account (Optional)
    public boolean removeAccount(String accountNumber) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        accounts.remove(account);

        CSVHandler.saveAccounts(accounts);

        return true;
    }
}