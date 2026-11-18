package model;

public class SavingsAccount extends Account implements InterestAccount {

    // Default constructor
    public SavingsAccount() {
        super();
    }

    // Deposit method
    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }

    // Calculate monthly interest
    @Override
    public double calculateInterest() {

        double interest = getBalance() * 0.0005;

        setBalance(getBalance() + interest);

        return interest;
    }
}