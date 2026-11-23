package controller;

import dao.AccountDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Account;
import model.ChequeAccount;
import model.InvestmentAccount;

public class WithdrawController {

    @FXML
    private Button withdrawalButton;

    @FXML
    private Button enterButton;

    @FXML
    private Button backButton;

    @FXML
    private TextField accountNumberfield;

    @FXML
    private TextField currentBalancefield;

    @FXML
    private TextField withdrawAmountfield;

    @FXML
    private TextField UpdatedBalancefield;

    @FXML
    private Label messageLabel;

    private Account selectedAccount;

    @FXML
    public void initialize() {

        currentBalancefield.setEditable(false);
        UpdatedBalancefield.setEditable(false);

        messageLabel.setText("");
    }

    @FXML
    private void handleENTER() {

        try {

            int accountNumber =
                    Integer.parseInt(
                            accountNumberfield.getText());

            selectedAccount =
                    AccountDAO.findAccount(
                            accountNumber);

            if (selectedAccount != null) {

                currentBalancefield.setText(
                        String.valueOf(
                                selectedAccount.getBalance()));

                messageLabel.setStyle(
                        "-fx-text-fill: green;");

                messageLabel.setText(
                        "Account loaded successfully");

            } else {

                currentBalancefield.clear();
                UpdatedBalancefield.clear();

                messageLabel.setStyle(
                        "-fx-text-fill: red;");

                messageLabel.setText(
                        "Account not found");
            }

        } catch (Exception e) {

            messageLabel.setStyle(
                    "-fx-text-fill: red;");

            messageLabel.setText(
                    "Invalid account number");
        }
    }

    @FXML
    private void handleConfirmWithdrawal() {

        try {

            if (selectedAccount == null) {

                messageLabel.setStyle(
                        "-fx-text-fill: red;");

                messageLabel.setText(
                        "Load an account first");

                return;
            }

            double withdrawAmount =
                    Double.parseDouble(
                            withdrawAmountfield.getText());

            if (withdrawAmount <= 0) {

                messageLabel.setStyle(
                        "-fx-text-fill: red;");

                messageLabel.setText(
                        "Invalid withdrawal amount");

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

                messageLabel.setStyle(
                        "-fx-text-fill: red;");

                messageLabel.setText(
                        "Withdrawals not allowed for Savings Account");

                return;
            }

            AccountDAO.updateBalance(
                    selectedAccount.getAccountNumber(),
                    selectedAccount.getBalance());

            UpdatedBalancefield.setText(
                    String.valueOf(
                            selectedAccount.getBalance()));

            messageLabel.setStyle(
                    "-fx-text-fill: green;");

            messageLabel.setText(
                    "Withdrawal successful");

        } catch (NumberFormatException e) {

            messageLabel.setStyle(
                    "-fx-text-fill: red;");

            messageLabel.setText(
                    "Please enter valid numbers");

        } catch (Exception e) {

            messageLabel.setStyle(
                    "-fx-text-fill: red;");

            messageLabel.setText(
                    "Error processing withdrawal");

            e.printStackTrace();
        }
    }

    @FXML
    private void handleBACK() {

        try {

            Parent root =
                    FXMLLoader.load(
                            getClass()
                                    .getResource(
                                            "/dashboard.fxml"));

            Stage stage =
                    (Stage) backButton
                            .getScene()
                            .getWindow();

            stage.setScene(
                    new Scene(root));

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}