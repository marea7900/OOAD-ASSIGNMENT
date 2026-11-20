package controller;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Account;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;




public class DepositController {
    @FXML
    public Button depositButton;
    @FXML
    public Button enterButton;
    @FXML
    private TextField accountNumberfield;

    @FXML
    private TextField currentBalancefield;

    @FXML
    private TextField depositAmountfield;

    @FXML
    private TextField updatedBalancefield;

    @FXML
    private Button backButton;




    @FXML
    public void initialize() {

        currentBalancefield.setEditable(false);
        updatedBalancefield.setEditable(false);
    }



    @FXML
    private void handleconfirmButton() {

        try {

            int accountNumber =
                    Integer.parseInt(
                            accountNumberfield.getText());

            double depositAmount =
                    Double.parseDouble(
                            depositAmountfield.getText());

            Account selectedAccount = null;

            for (Account account :
                    AccountController.getAccounts()) {

                if (account.getAccountNumber()
                        == accountNumber) {

                    selectedAccount = account;
                    break;
                }
            }

            if (selectedAccount == null) {

                System.out.println(
                        "Account not found");

                return;
            }

            currentBalancefield.setText(
                    String.valueOf(
                            selectedAccount.getBalance()));

            selectedAccount.deposit(
                    depositAmount);

            updatedBalancefield.setText(
                    String.valueOf(
                            selectedAccount.getBalance()));

            System.out.println(
                    "Deposit Successful");

            System.out.println(
                    "Current Balance: P"
                            + selectedAccount.getBalance());

        } catch (NumberFormatException e) {

            System.out.println(
                    "Please enter valid numbers");

        } catch (Exception e) {

            e.printStackTrace();
        }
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
    private Account selectedAccount;

    @FXML
    private void handleENTER() {

        int accountNumber =
                Integer.parseInt(
                        accountNumberfield.getText());

        for(Account account :
                AccountController.getAccounts()) {

            if(account.getAccountNumber()
                    == accountNumber) {

                selectedAccount = account;

                currentBalancefield.setText(
                        String.valueOf(
                                account.getBalance()));

                return;
            }
        }

        System.out.println("Account not found");
    }
}