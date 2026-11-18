package model;

public class ChequeAccount extends Account {

    // Attributes
    private String companyName;
    private String companyAddress;

    // Default constructor
    public ChequeAccount() {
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

    // Get company name
    public String getCompanyName() {
        return companyName;
    }

    // Get company address
    public String getCompanyAddress() {
        return companyAddress;
    }
}