package model;

public class InvestmentAccount extends Account implements InterestAccount {

    // Default constructor
    public InvestmentAccount() {
        super();
    }

    // Deposit method
    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }

    // Withdraw method
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > getBalance()) {
            System.out.println("Insufficient balance.");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful.");
        }
    }

    // Calculate monthly interest
    @Override
    public double calculateInterest() {

        double interest = getBalance() * 0.05;

        setBalance(getBalance() + interest);

        return interest;
    }
}