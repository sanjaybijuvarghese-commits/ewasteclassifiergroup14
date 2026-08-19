package application;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;

public class LoginController {

    @FXML private TextField username;
    @FXML private PasswordField password;
    @FXML private Label msg;

    @FXML
    public void handleLogin(ActionEvent event) {
        String user = username.getText();
        String pass = password.getText();

        if (user.isEmpty()) {
            msg.setText("Please enter Username");
            msg.setStyle("-fx-text-fill: red;");
            return;
        }

        if (pass.isEmpty()) {
            msg.setText("Please enter Password");
            msg.setStyle("-fx-text-fill: red;");
            return;
        }

        if (!pass.matches("[a-zA-Z0-9]+")) {
            msg.setText("Password must be alphanumeric");
            msg.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            File file = new File("users.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");
                if (user.equals(data[0]) && pass.equals(data[1])) {
                    msg.setText("Login Successful");
                    msg.setStyle("-fx-text-fill: green;");
                    sc.close();
                    Main.switchScene("main1.fxml");
                    return;
                }
            }
            sc.close();
            msg.setText("Invalid Username or Password");
            msg.setStyle("-fx-text-fill: red;");

        } catch (Exception e) {
            msg.setText("Error reading file");
            msg.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleRegister(ActionEvent event) {
        String user = username.getText();
        String pass = password.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            msg.setText("Enter username and password");
            msg.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            File file = new File("users.txt");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");
                if (user.equals(data[0])) {
                    msg.setText("Username already exists!");
                    msg.setStyle("-fx-text-fill: red;");
                    sc.close();
                    return;
                }
            }
            sc.close();

            FileWriter writer = new FileWriter(file, true);
            writer.write(user + "," + pass + "\n");
            writer.close();
            msg.setText("Registration Successful!");
            msg.setStyle("-fx-text-fill: green;");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}