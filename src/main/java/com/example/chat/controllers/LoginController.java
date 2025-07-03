package com.example.chat.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    public TextField usernameTextField;
    public Button loginButton;


    public void goToSignupPage(ActionEvent actionEvent) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/signup-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 800);
        Stage stage = (Stage) usernameTextField.getScene().getWindow();

        stage.setScene(scene);
    }

    public void goToMainUI(ActionEvent actionEvent) throws IOException{

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/mainchat-view.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        Scene scene = new Scene(loader.load(), 1000, 700);

        stage.setScene(scene);


    }
}
