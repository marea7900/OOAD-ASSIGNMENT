
package model;

public class Individual extends Customer {

    // Attributes
    private String firstName;
    private String surname;

    // Default constructor
    public Individual() {
        super();
    }

    // Parameterized constructor
    public Individual(int customerID, String firstName,String surname, String address) {

        super(customerID, "Individual", address);

        this.firstName = firstName;
        this.surname = surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    // Implementing the abstract method
    @Override
    public void openAccount() {
        System.out.println("Individual customer can open an account.");
    }

    // Display individual customer information
    @Override
    public String toString() {
        return super.toString()
                + "\nFirst Name: " + firstName
                + "\nSurname: " + surname;
    }
}
