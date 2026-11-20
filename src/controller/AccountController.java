package controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;

import model.Account;
import model.Company;
import model.Customer;
import model.Individual;
import model.SavingsAccount;
import model.ChequeAccount;
import model.InvestmentAccount;
import model.InterestAccount;

import java.util.ArrayList;

public class AccountController {

    private static ArrayList<Account> accounts =
            new ArrayList<>();

    @FXML
    private ComboBox<String> customerTypeCombo;

    @FXML
    private ComboBox<String> accountTypeCombo;

    @FXML
    private TextField customerIDfield;

    @FXML
    private TextField addressfield;

    @FXML
    private TextField firstNamefield;

    @FXML
    private TextField surnamefield;

    @FXML
    private TextField companyNamefield;

    @FXML
    private TextField accountNumberfield;

    @FXML
    private TextField initialBalancefield;

    @FXML
    private TextField branchfield;

    @FXML
    private Button backButton;

    @FXML
    public void initialize() {

        customerTypeCombo.getItems().addAll(
                "Individual",
                "Company"
        );

        accountTypeCombo.getItems().addAll(
                "Savings Account",
                "Cheque Account",
                "Investment Account"
        );
    }
    @FXML
    private void handleBACK() {

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/dashboard.fxml"));

            Stage stage = (Stage)
                    backButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    @FXML
    private void handleCREATEACCOUNT() {

        try {

            int customerID =
                    Integer.parseInt(
                            customerIDfield.getText());

            String address =
                    addressfield.getText();

            String firstName =
                    firstNamefield.getText();

            String surname =
                    surnamefield.getText();

            String companyName =
                    companyNamefield.getText();

            int accountNumber =
                    Integer.parseInt(
                            accountNumberfield.getText());

            double balance =
                    Double.parseDouble(
                            initialBalancefield.getText());

            String branch =
                    branchfield.getText();

            Customer customer = null;

            if (customerTypeCombo.getValue()
                    .equals("Individual")) {

                customer = new Individual(
                        customerID,
                        firstName,
                        surname,
                        address
                );

            } else if (customerTypeCombo.getValue()
                    .equals("Company")) {

                customer = new Company(
                        customerID,
                        companyName,
                        address
                );
            }

            Account account = null;

            if (accountTypeCombo.getValue()
                    .equals("Savings Account")) {

                account = new SavingsAccount();

            } else if (accountTypeCombo.getValue()
                    .equals("Cheque Account")) {

                account = new ChequeAccount();

            } else if (accountTypeCombo.getValue()
                    .equals("Investment Account")) {

                account = new InvestmentAccount();
            }


            account.setAccountNumber(accountNumber);
            account.setBalance(balance);
            account.setBranch(branch);
            account.setCustomer(customer);

            if (account instanceof InterestAccount) {

                InterestAccount interestAccount =
                        (InterestAccount) account;

                double interest =
                        interestAccount.calculateInterest();

                account.setBalance(
                        account.getBalance() + interest);
            }


            if (account instanceof InvestmentAccount
                    && account.getBalance() < 500) {

                System.out.println(
                        "Investment Account requires minimum balance of P500");

                return;
            }

            accounts.add(account);

            System.out.println();
            System.out.println("================================");
            System.out.println("ACCOUNT CREATED SUCCESSFULLY");
            System.out.println("================================");

            System.out.println(customer);

            System.out.println();

            System.out.println(account);

            System.out.println();

            System.out.println(
                    "Stored Accounts: "
                            + accounts.size());

            System.out.println("================================");

            customerIDfield.clear();
            addressfield.clear();
            firstNamefield.clear();
            surnamefield.clear();
            companyNamefield.clear();
            accountNumberfield.clear();
            initialBalancefield.clear();
            branchfield.clear();

        } catch (Exception e) {

            System.out.println(
                    "ERROR CREATING ACCOUNT"
            );

            e.printStackTrace();
        }
    }

    public static ArrayList<Account> getAccounts() {
        return accounts;
    }
}