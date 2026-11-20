package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Account;
import model.ChequeAccount;
import model.InvestmentAccount;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class WithdrawController {
    @FXML
    public Button withdrawalButton;
    @FXML
    public Button enterButton;
    @FXML
    private TextField accountNumberfield;

    @FXML
    private TextField currentBalancefield;

    @FXML
    private TextField withdrawAmountfield;

    @FXML
    private TextField UpdatedBalancefield;

    @FXML
    private Button backButton;

    @FXML
    public void initialize() {

        currentBalancefield.setEditable(false);
        UpdatedBalancefield.setEditable(false);
    }

    @FXML
    private void handleConfirmWithdrawal() {

        try {

            int accountNumber =
                    Integer.parseInt(
                            accountNumberfield.getText());

            double withdrawAmount =
                    Double.parseDouble(
                            withdrawAmountfield.getText());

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

            if (selectedAccount instanceof InvestmentAccount) {

                ((InvestmentAccount)
                        selectedAccount)
                        .withdraw(withdrawAmount);

            } else if (selectedAccount instanceof ChequeAccount) {

                ((ChequeAccount)
                        selectedAccount)
                        .withdraw(withdrawAmount);

            } else {

                System.out.println(
                        "Withdrawals not allowed for Savings Account");

                return;
            }

            UpdatedBalancefield.setText(
                    String.valueOf(
                            selectedAccount.getBalance()));

            System.out.println(
                    "Withdrawal Successful");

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