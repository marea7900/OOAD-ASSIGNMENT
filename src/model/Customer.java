
package model;

public abstract class Customer {

    // Attributes
    private int customerID;
    private String customerType;
    private String address;

    // Default constructor
    public Customer() {

    }

    // Parameterized constructor
    public Customer(int customerID, String customerType, String address) {
        this.customerID = customerID;
        this.customerType = customerType;
        this.address = address;
    }
    public int getCustomerID() {
        return customerID;
    }

    // Abstract method
    public abstract void openAccount();

    // Getter
    public String getAddress() {
        return address;
    }

    // Setter
    public void setAddress(String address) {
        this.address = address;
    }

    // toString method
    @Override
    public String toString() {
        return "Customer ID: " + customerID
                + "\nCustomer Type: " + customerType
                + "\nAddress: " + address;
    }
}
