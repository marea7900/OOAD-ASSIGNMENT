
package model;

public class Company extends Customer {

    // Attribute
    private String companyName;

    // Default constructor
    public Company() {
        super();
    }

    // Parameterized constructor
    public Company(int customerID, String companyName, String address) {
        super(customerID, "Company", address);
        this.companyName = companyName;
    }

    // Getter
    public String getCompanyName() {
        return companyName;
    }

    // Setter
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    // Implementing the abstract method
    @Override
    public void openAccount() {
        System.out.println("Company  can open an account.");
    }



    // Display company information
    @Override
    public String toString() {
        return super.toString()
                + "\nCompany Name: " + companyName;
    }
}
