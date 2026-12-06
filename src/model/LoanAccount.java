package model;

public class LoanAccount extends Account {

    private double loanLimit;
    private double amountDue;

    // Constructor
    public LoanAccount(String accountNumber,
                       String accountHolderName,
                       String branch,
                       String phone,
                       double balance,
                       double loanLimit) {

        super(accountNumber, accountHolderName, branch, phone, balance);

        this.loanLimit = loanLimit;
        this.amountDue = 0;
    }

    // Constructor for loading data from CSV
    public LoanAccount(String accountNumber,
                       String accountHolderName,
                       String branch,
                       String phone,
                       double balance,
                       double loanLimit,
                       double amountDue) {

        super(accountNumber, accountHolderName, branch, phone, balance);

        this.loanLimit = loanLimit;
        this.amountDue = amountDue;
    }

    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            return;
        }

        // Loan repayment
        if (amount > amountDue) {
            amount = amountDue;
        }

        amountDue -= amount;
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            return;
        }

        // Borrowing money
        if (amountDue + amount <= loanLimit) {

            amountDue += amount;
            balance += amount;

        }
    }

    // Getters

    public double getLoanLimit() {
        return loanLimit;
    }

    public double getAmountDue() {
        return amountDue;
    }

    // Setters

    public void setLoanLimit(double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void setAmountDue(double amountDue) {
        this.amountDue = amountDue;
    }

    @Override
    public String toString() {

        return "Loan," +
                getAccountNumber() + "," +
                getAccountHolderName() + "," +
                getPhone() + "," +
                getBranch() + "," +
                getBalance() + "," +
                loanLimit + "," +
                amountDue;
    }
}