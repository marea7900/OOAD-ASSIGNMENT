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
    public Account(int accountNumber,
                   double balance,
                   String branch,
                   Customer customer) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.customer = customer;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            System.out.println(
                    "Deposit successful."
            );

        } else {

            System.out.println(
                    "Invalid deposit amount."
            );
        }
    }

    // Getters

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getBranch() {
        return branch;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Setters

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    // Display account information

    @Override
    public String toString() {

        return "Account Number: "
                + accountNumber
                + "\nBalance: BWP "
                + balance
                + "\nBranch: "
                + branch
                + "\nCustomer: "
                + customer;
    }
}