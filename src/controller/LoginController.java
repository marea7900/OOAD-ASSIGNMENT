package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import model.Account;

public class LoginController {

    public static Account loggedInAccount;

    @FXML
    private TextField userField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private void handleLogin() {

        String username = userField.getText();
        String password = passwordField.getText();

        if (username.equals("admin") && password.equals("1234")) {

            try {

                Parent root = FXMLLoader.load(
                        getClass().getResource("/dashboard.fxml"));

                Stage stage =
                        (Stage) userField.getScene().getWindow();

                Scene scene = new Scene(root);

                stage.setScene(scene);
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            System.out.println("Invalid Username or Password");
        }
    }

}