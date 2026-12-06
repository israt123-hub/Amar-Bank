package model;

public abstract class Account {

    private String accountNumber;
    private String accountHolderName;
    private String branch;
    private String phone;
    protected double balance;

    // Constructor
    public Account(String accountNumber, String accountHolderName,
                   String branch, String phone, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.branch = branch;
        this.phone = phone;
        this.balance = balance;
    }

    // Abstract Methods
    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    // Common Methods
    public boolean transferFunds(Account destination, double amount) {

        if (destination == null || amount <= 0) {
            return false;
        }

        if (this instanceof SavingsAccount) {

            if (balance < amount) {
                return false;
            }

            withdraw(amount);
            destination.deposit(amount);
            return true;
        }

        // Loan account can transfer by borrowing (subject to loan limit)
        double oldBalance = balance;

        withdraw(amount);

        if (balance > oldBalance) {
            destination.deposit(amount);
            return true;
        }

        return false;
    }
    public void updatePhone(String newPhone) {
        this.phone = newPhone;
    }

    public void shiftBranch(String newBranch) {
        this.branch = newBranch;
    }

    // Getters

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getBranch() {
        return branch;
    }

    public String getPhone() {
        return phone;
    }

    public double getBalance() {
        return balance;
    }

    // Setters

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {

        return accountNumber + "," +
                accountHolderName + "," +
                phone + "," +
                branch + "," +
                balance;
    }
}