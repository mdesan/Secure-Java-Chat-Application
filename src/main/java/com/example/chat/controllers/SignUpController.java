package com.example.chat.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class SignUpController {
    public TextField usernameTextField;

    public void goToLoginPage(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 800);
        Stage stage = (Stage) usernameTextField.getScene().getWindow();

        stage.setScene(scene);
    }

    public void handleSignup(ActionEvent actionEvent) throws IOException{



    }

}
