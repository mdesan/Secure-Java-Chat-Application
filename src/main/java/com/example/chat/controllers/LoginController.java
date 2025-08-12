package com.example.chat.controllers;

import com.example.chat.db.UserDAO;
import com.example.chat.models.User;
import com.example.chat.util.PasswordUtil;
import com.example.chat.util.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    public Button loginButton;
    public TextField usrOrEmailTextField;
    public Label invalidCredsLabel;
    public TextField passwordTextField;

    private MainChatController controller;


    public void goToSignupPage(ActionEvent actionEvent) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/signup-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 800);
        Stage stage = (Stage) usrOrEmailTextField.getScene().getWindow();

        stage.setScene(scene);
    }

//    public void goToMainUI(ActionEvent actionEvent) throws IOException{
//
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/mainchat-view.fxml"));
//        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
//        Scene scene = new Scene(loader.load(), 850, 750);
//
//        stage.setScene(scene);
//
//
//
//    }


    public void handleLogin(ActionEvent actionEvent) throws IOException {

        invalidCredsLabel.setManaged(false);
        invalidCredsLabel.setVisible(false);

        String usrOrEmail = usrOrEmailTextField.getText();
        String pwInput = passwordTextField.getText();

        boolean isAnEmail = UserDAO.isEmailTaken(usrOrEmail);
        boolean isAPassword = UserDAO.isEmailTaken(usrOrEmail);

        if (!isAnEmail && !isAPassword){

            invalidCredsLabel.setText("Invalid username, email, or password. Try again.");
            invalidCredsLabel.setManaged(true);
            invalidCredsLabel.setVisible(true);

        }

        if(usrOrEmail.isEmpty() || pwInput.isEmpty()){
            invalidCredsLabel.setText("Please enter all fields.");
            invalidCredsLabel.setVisible(true);
            invalidCredsLabel.setManaged(true);
        }

        else{
            User user = UserDAO.getUserFromDatabase(usrOrEmail);

            if(user==null){
                invalidCredsLabel.setText("Invalid username, email, or password. Try again.");
                invalidCredsLabel.setManaged(true);
                invalidCredsLabel.setVisible(true);
            }
            else{
                boolean doesPwMatch = PasswordUtil.verifyPassword(pwInput, user.getHashedPassword());

                if(!doesPwMatch){
                    invalidCredsLabel.setText("Invalid username, email, or password. Try again.");
                    invalidCredsLabel.setManaged(true);
                    invalidCredsLabel.setVisible(true);
                }
                else{

                    invalidCredsLabel.setManaged(false);
                    invalidCredsLabel.setVisible(false);

                    Session.clear();
                    Session.setCurrentUser(user);



//                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/mainchat-view.fxml"));
//                    Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
//                    Scene scene = new Scene(loader.load(), 850, 750);
//
//                    stage.setScene(scene);


                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/chat/mainchat-view.fxml"));
                    Scene scene = new Scene(loader.load(), 850, 750);

// ✅ THIS is where you get the FXML-wired controller
                    MainChatController controller = loader.getController();

// ✅ Now it's safe to call
                    controller.refreshContacts();

// ✅ Set the scene after you're done with logic
                    Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
                    stage.setScene(scene);


                    controller.refreshContacts();


                }
            }

        }






    }


}
