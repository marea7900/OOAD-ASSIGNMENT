package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private Button createAccountButton;

    @FXML
    private Button depositButton;

    @FXML
    private Button withdrawalButton;

    @FXML
    private Button logoutButton;

    @FXML
    private void handleCREATEACCOUNT() {

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/account.fxml"));

            Stage stage = (Stage) createAccountButton
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    private void handleDEPOSIT() {

        System.out.println("Deposit button clicked");

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/deposit.fxml"));

            System.out.println("Deposit.fxml found");

            Stage stage = (Stage) depositButton
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            System.out.println("ERROR OPENING DEPOSIT");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleWITHDRAW() {

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/withdraw.fxml"));

            Stage stage = (Stage) withdrawalButton
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @FXML
    private void handleLOGOUT() {

        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("/login.fxml"));

            Stage stage = (Stage)
                    logoutButton.getScene()
                            .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

}