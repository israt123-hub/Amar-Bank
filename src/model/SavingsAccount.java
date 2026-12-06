package model;

public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber,
                          String accountHolderName,
                          String branch,
                          String phone,
                          double balance) {

        super(accountNumber, accountHolderName, branch, phone, balance);
    }

    @Override
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    public void withdraw(double amount) {

        if (amount > 0 && balance >= amount) {
            balance -= amount;
        }
    }

    @Override
    public String toString() {

        return "Savings," +
                getAccountNumber() + "," +
                getAccountHolderName() + "," +
                getPhone() + "," +
                getBranch() + "," +
                getBalance() + ",0,0";
    }
}