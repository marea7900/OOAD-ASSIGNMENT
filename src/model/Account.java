
package model;

public abstract class Account {

    // Attributes
    private int accountNumber;
    private double balance;
    private String branch;
    private Customer customer;

    // Default constructor
    public Account() {

    }

    // Parameterized constructor
    public Account(int accountNumber, double balance,
                   String branch, Customer customer) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.customer = customer;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Getter for account number
    public int getAccountNumber() {
        return accountNumber;
    }

    // Setter for balance
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Setter for account number
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Display account information
    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + "\nBalance: BWP " + balance
                + "\nBranch: " + branch
                + "\nCustomer: " + customer;
    }
}
